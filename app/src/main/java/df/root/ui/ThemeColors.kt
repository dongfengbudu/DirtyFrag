package df.root.ui

import androidx.compose.ui.graphics.Color
import df.root.ThemePalette
import top.yukonga.miuix.kmp.theme.Colors
import top.yukonga.miuix.kmp.theme.lightColorScheme

/**
 * Miuix's colour roles, filled from the app's own [ThemePalette].
 *
 * <p>MiuixTheme's defaults are blue - primary #3482FF on light, #277AF7 on dark - over a
 * neutral #242424 background. This screen used to paint its greens by hand and leave the
 * card and the radio ring to those defaults, so the selection dot came out blue on a
 * green-black page and the card was Miuix grey rather than the app's surface. Filling the
 * roles from the palette is what makes the Compose island and the framework console one
 * theme: there is no second opinion here about what "primary" or "surface" means.
 *
 * <p>Only the roles these Composable screens actually read are mapped - the card fill, the
 * preference rows' title/summary, primary for the selected row and the radio ring, the
 * background, the outline and the divider. The unset roles keep Miuix's defaults because
 * nothing on this screen draws them.
 */
internal fun miuixColors(palette: ThemePalette): Colors = lightColorScheme(
    // Accent: the selection dot, the selected row's title, the Done action.
    primary = Color(palette.primary),
    onPrimary = Color(palette.onPrimary),
    primaryVariant = Color(palette.primary),
    onPrimaryVariant = Color(palette.onPrimary),
    primaryContainer = Color(palette.primaryContainer),
    onPrimaryContainer = Color(palette.primary),

    // The page itself.
    background = Color(palette.background),
    onBackground = Color(palette.onBackground),
    // Group labels (SmallTitle) and the footnote.
    onBackgroundVariant = Color(palette.textSecondary),

    // Cards and rows: Miuix fills a Card with surfaceContainer and tints the row title
    // with onSurfaceContainer, so these two decide what the settings list looks like.
    surface = Color(palette.surface),
    onSurface = Color(palette.onSurface),
    surfaceContainer = Color(palette.surface),
    onSurfaceContainer = Color(palette.onSurface),
    onSurfaceContainerVariant = Color(palette.textSecondary),
    surfaceContainerHigh = Color(palette.surfaceHigh),
    onSurfaceContainerHigh = Color(palette.textSecondary),
    surfaceContainerHighest = Color(palette.surfaceHigh),
    onSurfaceContainerHighest = Color(palette.onSurface),
    surfaceVariant = Color(palette.surfaceHigh),
    onSurfaceSecondary = Color(palette.textSecondary),
    // A row's summary, and the dimmer of the two row action tints.
    onSurfaceVariantSummary = Color(palette.textSecondary),
    onSurfaceVariantActions = Color(palette.textDisabled),

    disabledOnSurface = Color(palette.textDisabled),
    outline = Color(palette.outline),
    dividerLine = Color(palette.divider),

    error = Color(palette.error),
    onError = Color(palette.onPrimary),
)
