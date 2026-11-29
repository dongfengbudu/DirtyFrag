package df.root.ui

import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.WindowInsetsController
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import df.root.ThemePalette
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * The appearance screen, in Compose. The exploit screen stays framework View based; this
 * is the one Compose island, and it is themed from the same [ThemePalette] the console
 * draws with - not from Miuix's blue defaults.
 *
 * <p>The preview follows the choice as it is made: picking "light" repaints this very
 * screen, so the owner sees the ramp before going back to it.
 */
class SettingsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = createDeviceProtectedStorageContext()
            .getSharedPreferences("dfroot", MODE_PRIVATE)
        val stored = prefs.getInt(ThemePalette.PREF_APPEARANCE, ThemePalette.APPEARANCE_SYSTEM)

        // The theme's window background follows the phone's night setting, not the choice
        // stored here, so a dark choice on a light phone opened on a white flash. Painting
        // the resolved background onto the window closes that gap before the first frame.
        window.setBackgroundDrawable(
            ColorDrawable(ThemePalette.forChoice(stored, this).background)
        )
        // Ask for edge-to-edge on every level, not only where Android 15 enforces it: the
        // page pads by the window insets, and it should pad by the same ones on Android 12
        // as on 16 rather than depending on the platform's own choice.
        enableEdgeToEdge()

        setContent {
            var choice by remember { mutableStateOf(stored) }
            val palette = remember(choice) {
                ThemePalette.forChoice(choice, this@SettingsActivity)
            }
            // The bar glyphs follow the picked theme, not the phone's: forcing dark over a
            // light phone would otherwise leave dark status-bar icons on a near-black page.
            // Window.insetsController is API 30 and minSdk here is 31, so this needs no
            // androidx.core on the compile path - the activity dependency alone is enough.
            SideEffect {
                val appearance = if (palette.dark) 0 else (
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS or
                        WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
                    )
                window.insetsController?.setSystemBarsAppearance(
                    appearance,
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS or
                        WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS,
                )
            }

            MiuixTheme(colors = remember(palette) { miuixColors(palette) }) {
                SettingsScreen(
                    palette = palette,
                    choice = choice,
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
