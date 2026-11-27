plugins {
    id("com.android.application") version "9.4.0" apply false
    // Only the Compose compiler plugin. Kotlin itself comes from AGP 9's built-in Kotlin, which
    // resolves KGP for us; the 2.4.20 declared here is also what aligns KGP to 2.4.20, since
    // AGP 9.4 on its own would settle on its 2.2.10 minimum.
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.20" apply false
}
