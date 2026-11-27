package df.root;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;

/**
 * One palette, two appearances: the app used to paint every colour in place, so a theme
 * could only ever be a second coat of paint on a dark screen. The colours now live here,
 * in roles rather than literals, and every view that draws something asks this class for
 * the role it needs - which is also why switching themes cannot leave half the screen
 * behind: there is only one place the answer comes from.
 *
 * <p>The two ramps are Miuix's own lightColorScheme() and darkColorScheme() values, so the
 * Compose settings screen and the framework views next to it agree on what "primary" or
 * "surface" means. The greys that Miuix leaves unset (a card's rest fill, a disabled pill)
 * are derived from its surface/outline roles rather than invented, so the whole app still
 * reads as one theme instead of a Miuix screen bolted onto a OneUI one.
 */
public final class ThemePalette {

    /** Stored in dfroot prefs: the appearance the owner picked. */
    public static final String PREF_APPEARANCE = "ui_appearance";

    /** Follow the system's day/night setting. The shipped default. */
    public static final int APPEARANCE_SYSTEM = 0;
    public static final int APPEARANCE_LIGHT = 1;
    public static final int APPEARANCE_DARK = 2;

    /** True when this palette is the dark ramp. */
    public final boolean dark;

    // ---- background and text ------------------------------------------------
    public final int background;
    public final int onBackground;
    public final int textSecondary;
    public final int textDisabled;

    // ---- surfaces -----------------------------------------------------------
    public final int surface;
    public final int onSurface;
    public final int surfaceHigh;
    public final int onSurfaceHigh;
    public final int outline;
    public final int divider;

    // ---- accent -------------------------------------------------------------
    public final int primary;
    public final int onPrimary;
    /** The tint behind a selected row in the appearance screen. */
    public final int primaryContainer;

    // ---- semantic -----------------------------------------------------------
    public final int error;
    public final int success;
    public final int warning;

    // ---- cards (DraggableCardView) ------------------------------------------
    public final int cardRest;
    public final int cardHeld;
    public final int cardStroke;

    // ---- the run pill (PillButton) ------------------------------------------
    public final int pillFill;
    public final int pillStroke;
    public final int pillText;
    public final int pillFillDisabled;
    public final int pillStrokeDisabled;
    public final int pillTextDisabled;

    // ---- switches (OneUiSwitch) ---------------------------------------------
    public final int switchOnTrack;
    public final int switchOnThumb;
    public final int switchOffTrack;
    public final int switchOffThumb;

    // ---- progress bar (TwoStepProgressView) ---------------------------------
    public final int progressTrack;
    public final int progressFill;
    public final int progressFillSettled;
    public final int progressLabel;
    public final int progressLabelSettled;

    // ---- log fade (BottomFadeView) ------------------------------------------
    public final int fadeColor;

    // ---- toolbar and popups -------------------------------------------------
    public final int barBackground;
    public final int popupBackground;
    public final int rowText;
    public final int rowTextDim;

    private ThemePalette(boolean dark,
                         int background, int onBackground, int textSecondary, int textDisabled,
                         int surface, int onSurface, int surfaceHigh, int onSurfaceHigh,
                         int outline, int divider,
                         int primary, int onPrimary, int primaryContainer,
                         int error, int success, int warning,
                         int cardRest, int cardHeld, int cardStroke,
                         int pillFill, int pillStroke, int pillText,
                         int pillFillDisabled, int pillStrokeDisabled, int pillTextDisabled,
                         int switchOnTrack, int switchOnThumb,
                         int switchOffTrack, int switchOffThumb,
                         int progressTrack, int progressFill, int progressFillSettled,
                         int progressLabel, int progressLabelSettled,
                         int fadeColor,
                         int barBackground, int popupBackground, int rowText, int rowTextDim) {
        this.dark = dark;
        this.background = background;
        this.onBackground = onBackground;
        this.textSecondary = textSecondary;
        this.textDisabled = textDisabled;
        this.surface = surface;
        this.onSurface = onSurface;
        this.surfaceHigh = surfaceHigh;
        this.onSurfaceHigh = onSurfaceHigh;
        this.outline = outline;
        this.divider = divider;
        this.primary = primary;
        this.onPrimary = onPrimary;
        this.primaryContainer = primaryContainer;
        this.error = error;
        this.success = success;
        this.warning = warning;
        this.cardRest = cardRest;
        this.cardHeld = cardHeld;
        this.cardStroke = cardStroke;
        this.pillFill = pillFill;
        this.pillStroke = pillStroke;
        this.pillText = pillText;
        this.pillFillDisabled = pillFillDisabled;
        this.pillStrokeDisabled = pillStrokeDisabled;
        this.pillTextDisabled = pillTextDisabled;
        this.switchOnTrack = switchOnTrack;
        this.switchOnThumb = switchOnThumb;
        this.switchOffTrack = switchOffTrack;
        this.switchOffThumb = switchOffThumb;
        this.progressTrack = progressTrack;
        this.progressFill = progressFill;
        this.progressFillSettled = progressFillSettled;
        this.progressLabel = progressLabel;
        this.progressLabelSettled = progressLabelSettled;
        this.fadeColor = fadeColor;
        this.barBackground = barBackground;
        this.popupBackground = popupBackground;
        this.rowText = rowText;
        this.rowTextDim = rowTextDim;
    }

    /**
     * The dark ramp. Miuix's darkColorScheme() surfaces, with the cards taken from its
     * surfaceContainer so a card can still be told from the window behind it.
     */
    public static ThemePalette dark() {
        return new ThemePalette(
                true,
                0xFF1B1B1D,     // background
                0xFFF2F2F2,     // onBackground
                0xFFB8B8B8,     // textSecondary
                0xFF8A8A8A,     // textDisabled - ~4.2:1 on the window and on a disabled pill
                0xFF242424,     // surface
                0xFFF2F2F2,     // onSurface
                0xFF323234,     // surfaceHigh
                0xFFF5F5F5,     // onSurfaceHigh
                0xFF404040,     // outline
                0xFF393939,     // divider
                0xFF277AF7,     // primary
                0xFFFFFFFF,     // onPrimary
                0xFF338FE4,     // primaryContainer
                0xFFF12522,     // error
                0xFFAEEA00,     // success
                0xFFFFB300,     // warning
                0xFF242424,     // cardRest
                0xFF3A3A3C,     // cardHeld
                0xFFFFFFFF,     // cardStroke
                0xFF277AF7,     // pillFill
                0xFF5DAAFF,     // pillStroke
                0xFFFFFFFF,     // pillText
                0xFF2A2A2C,     // pillFillDisabled
                0xFF2A2A2C,     // pillStrokeDisabled
                0xFF8A8A8A,     // pillTextDisabled
                0xFF277AF7,     // switchOnTrack
                0xFFFFFFFF,     // switchOnThumb
                0xFF505050,     // switchOffTrack
                0xFFCFCFCF,     // switchOffThumb
                0xFF393939,     // progressTrack
                0xFF277AF7,     // progressFill
                0xFF2A2A2C,     // progressFillSettled
                0xFFF2F2F2,     // progressLabel
                0xFF47474A,     // progressLabelSettled
                0xFF1B1B1D,     // fadeColor
                0xFF1B1B1D,     // barBackground
                0xFF2A2A2C,     // popupBackground
                0xFFE8E8E8,     // rowText
                0xFF9E9E9E      // rowTextDim
        );
    }

    /**
     * The light ramp. Same roles, Miuix's lightColorScheme() values - this is the half the
     * app never had, and the reason a phone in daylight only ever showed a black screen.
     */
    public static ThemePalette light() {
        return new ThemePalette(
                false,
                0xFFF4F4F6,     // background
                0xFF111114,     // onBackground
                0xFF5B5B62,     // textSecondary
                0xFF75757F,     // textDisabled - ~4.1:1 on the window and on a disabled pill
                0xFFFFFFFF,     // surface
                0xFF111114,     // onSurface
                0xFFF0F0F3,     // surfaceHigh
                0xFF111114,     // onSurfaceHigh
                0xFFD9D9DE,     // outline
                0xFFE4E4E9,     // divider
                0xFF2B6FD8,     // primary - darkened from Miuix's 0x3482FF for 4.8:1 white
                0xFFFFFFFF,     // onPrimary
                0xFFD6E4FA,     // primaryContainer - a tint behind the selected row
                0xFFE94634,     // error
                0xFF7CB342,     // success
                0xFFF29B00,     // warning
                0xFFFFFFFF,     // cardRest
                0xFFE9E9EF,     // cardHeld
                0xFF2B6FD8,     // cardStroke
                0xFF2B6FD8,     // pillFill
                0xFF2B6FD8,     // pillStroke
                0xFFFFFFFF,     // pillText
                0xFFF0F0F3,     // pillFillDisabled
                0xFFE4E4E9,     // pillStrokeDisabled
                0xFF75757F,     // pillTextDisabled
                0xFF2B6FD8,     // switchOnTrack
                0xFFFFFFFF,     // switchOnThumb
                0xFFE0E0E6,     // switchOffTrack
                0xFFFFFFFF,     // switchOffThumb
                0xFFE4E4E9,     // progressTrack
                0xFF2B6FD8,     // progressFill
                0xFFDCDCE3,     // progressFillSettled
                0xFF111114,     // progressLabel
                0xFFB0B0B8,     // progressLabelSettled
                0xFFF4F4F6,     // fadeColor
                0xFFF4F4F6,     // barBackground
                0xFFF7F7FA,     // popupBackground
                0xFF111114,     // rowText
                0xFF5B5B62      // rowTextDim
        );
    }

    /** The palette the owner's stored choice resolves to right now. */
    public static ThemePalette current(Context context) {
        SharedPreferences sp = context.createDeviceProtectedStorageContext()
                .getSharedPreferences("dfroot", Context.MODE_PRIVATE);
        return forChoice(sp.getInt(PREF_APPEARANCE, APPEARANCE_SYSTEM), context);
    }

    /** Resolve a stored choice against the system's current night setting. */
    public static ThemePalette forChoice(int choice, Context context) {
        if (choice == APPEARANCE_LIGHT) return light();
        if (choice == APPEARANCE_DARK) return dark();
        return systemIsDark(context) ? dark() : light();
    }

    public static boolean systemIsDark(Context context) {
        int night = context.getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK;
        return night == Configuration.UI_MODE_NIGHT_YES;
    }
}
