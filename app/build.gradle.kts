plugins {
    id("com.android.application")
    // No org.jetbrains.kotlin.android here, and that is not an oversight: AGP 9 compiles Kotlin
    // itself (built-in Kotlin), and the standalone kotlin-android plugin is incompatible with AGP
    // 9's new DSL - applying it fails configuration with "is no longer required for Kotlin
    // support since AGP 9.0". The Compose compiler plugin is a separate artifact and is still
    // required, built-in Kotlin included.
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "df.root"
    compileSdk = 37

    defaultConfig {
        applicationId = "df.root"
        // 31, not upstream's 32. The 32 came from upstream's initial commit and nothing here needs
        // it: nothing in the app calls an API above 31 (IpSecManager/UdpEncapsulationSocket are 28,
        // the device-protected storage context is 24, the two splash-screen theme attributes are 31,
        // and the log normaliser uses the Matcher overloads carried since the first API level - the
        // API 34 ones threw NoSuchMethodError below Android 14). So 12L-only was pure loss: it kept
        // every Android 12 phone out at install time for no reason.
        // This widens who can INSTALL, not who can root - the module table still bottoms out at
        // dfroot-android12-5.10.ko. See the 1.18 section of CHANGELOG.md.
        minSdk = 31
        targetSdk = 37
        // 1.19 / 36, prepared but not tagged or released yet. The Build workflow scrapes release
        // notes by matching the tag against the CHANGELOG heading, so this version and `## 1.19` have
        // to agree. The version pill, the log header ExploitRunner writes and everything else read
        // these two lines through BuildConfig, so this is the only place the identity lives.
        versionCode = 36
        versionName = "1.19"

        ndk {
            abiFilters += listOf("arm64-v8a")
        }
    }

    signingConfigs {
        create("keystore") {
            storeFile = file("keystore.jks")
            storePassword = "dirtyfrag"
            keyAlias = "dirtyfrag"
            keyPassword = "dirtyfrag"
        }
    }

    buildTypes {
        debug {
            // A clean checkout has no release keystore. Fall back to AGP's
            // default debug key in that case, so local and pull-request debug
            // builds do not need the release secret.
            if (file("keystore.jks").exists()) {
                signingConfig = signingConfigs.getByName("keystore")
            }
        }
        release {
            signingConfig = signingConfigs.getByName("keystore")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        // Built-in Kotlin takes its jvmTarget from targetCompatibility, so this is the only place
        // the bytecode level is written down - no kotlin { } block needed.
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    lint {
        checkReleaseBuilds = false
    }

    buildFeatures {
        // No generated viewbinding: df.root.ActivityMainBinding is still hand-written.
        viewBinding = false
        // Compose is isolated to the Miuix settings/theme screen; the exploit screen
        // remains the existing framework View hierarchy.
        compose = true
        // The toolbar version pill reads BuildConfig.VERSION_NAME.
        buildConfig = true
    }

    externalNativeBuild {
        cmake {
            path("src/main/jni/CMakeLists.txt")
        }
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }
}

// AGP 9 removed the old applicationVariants API; this is the replacement.
androidComponents {
    onVariants { variant ->
        variant.outputs.forEach { output ->
            output.outputFileName.set("dirtyfrag.apk")
        }
    }
}

dependencies {
    // Miuix is used by the optional Compose settings/theme screen. The exploit screen
    // intentionally stays on framework widgets and the custom df.root views.
    implementation("top.yukonga.miuix.kmp:miuix-ui:0.9.4")
    // The preference components (RadioButtonPreference, HorizontalDivider, the row metric
    // defaults) are what the appearance screen is built from - a settings list should be a
    // Miuix settings list, not hand-laid-out rows beside one.
    implementation("top.yukonga.miuix.kmp:miuix-preference:0.9.4")
    implementation("androidx.activity:activity-compose:1.13.0")
}
