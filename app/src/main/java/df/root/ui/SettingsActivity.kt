package df.root.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeController

/** Compose island for appearance settings; the exploit screen stays framework View based. */
class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = createDeviceProtectedStorageContext()
            .getSharedPreferences("dfroot", MODE_PRIVATE)
        setContent {
            MiuixTheme(
                controller = ThemeController(colorSchemeMode = ColorSchemeMode.Dark),
            ) {
                SettingsScreen(
                    initialMiuix = prefs.getBoolean("ui_theme_miuix", false),
                    onMiuixChanged = { enabled ->
                        prefs.edit().putBoolean("ui_theme_miuix", enabled).apply()
                    },
                    onBack = { finish() },
                )
            }
        }
    }
}
