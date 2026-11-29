package df.root.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import df.root.ThemePalette
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeController

/**
 * The appearance screen, in Compose. The exploit screen stays framework View based; this
 * is the one Compose island, and it shares its palette roles with ThemePalette so the two
 * halves of the app agree on what primary and surface mean.
 *
 * <p>The preview itself follows the choice as it is made: picking "light" repaints this
 * very screen, so the owner sees the ramp before going back to it.
 */
class SettingsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = createDeviceProtectedStorageContext()
            .getSharedPreferences("dfroot", MODE_PRIVATE)

        setContent {
            var choice by remember {
                mutableStateOf(
                    prefs.getInt(ThemePalette.PREF_APPEARANCE, ThemePalette.APPEARANCE_SYSTEM)
                )
            }
            val mode = when (choice) {
                ThemePalette.APPEARANCE_LIGHT -> ColorSchemeMode.Light
                ThemePalette.APPEARANCE_DARK -> ColorSchemeMode.Dark
                else -> ColorSchemeMode.System
            }
            // Keyed on the mode so a new controller is built when the choice changes;
            // ThemeController's mode is not observed by this screen's recomposition.
            val controller = remember(mode) { ThemeController(colorSchemeMode = mode) }

            MiuixTheme(controller = controller) {
                SettingsScreen(
                    choice = choice,
                    isDark = when (choice) {
                        ThemePalette.APPEARANCE_LIGHT -> false
                        ThemePalette.APPEARANCE_DARK -> true
                        else -> ThemePalette.systemIsDark(this@SettingsActivity)
                    },
                    onChoiceChanged = { picked ->
                        choice = picked
                        prefs.edit().putInt(ThemePalette.PREF_APPEARANCE, picked).apply()
                    },
                    onBack = { finish() },
                )
            }
        }
    }
}
