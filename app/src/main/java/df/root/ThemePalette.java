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

    /** Deep green-black ramp for an operational device console. */
    public static ThemePalette dark() {
        return new ThemePalette(
                true,
                0xFF0B1110,     // background
                0xFFF1F7F4,     // onBackground
                0xFFA9B8B1,     // textSecondary
                0xFF78877F,     // textDisabled
                0xFF121C1A,     // surface
                0xFFF1F7F4,     // onSurface
                0xFF1C2925,     // surfaceHigh
                0xFFF5FAF7,     // onSurfaceHigh
                0xFF385048,     // outline
                0xFF263932,     // divider
                0xFF19C37D,     // primary
                0xFF04140E,     // onPrimary
                0xFF123D2C,     // primaryContainer
                0xFFFF6B6B,     // error
                0xFF19C37D,     // success
                0xFFF5B94C,     // warning
                0xFF121C1A,     // cardRest
                0xFF1D3029,     // cardHeld
                0xFF73D9AC,     // cardStroke
                0xFF19C37D,     // pillFill
                0xFF73D9AC,     // pillStroke
                0xFF04140E,     // pillText
                0xFF1B2924,     // pillFillDisabled
                0xFF263932,     // pillStrokeDisabled
                0xFF8FA098,     // pillTextDisabled
                0xFF19C37D,     // switchOnTrack
                0xFF04140E,     // switchOnThumb
                0xFF31413B,     // switchOffTrack
                0xFFAEC0B7,     // switchOffThumb
                0xFF263932,     // progressTrack
                0xFF19C37D,     // progressFill
                0xFF2B3934,     // progressFillSettled
                0xFFF1F7F4,     // progressLabel
                0xFF76877F,     // progressLabelSettled
                0xFF0B1110,     // fadeColor
                0xFF0B1110,     // barBackground
                0xFF17231F,     // popupBackground
                0xFFE2EEE8,     // rowText
                0xFF9BAEA4      // rowTextDim
        );
    }

    /** Light mint ramp paired with the dark console palette. */
    public static ThemePalette light() {
        return new ThemePalette(
                false,
                0xFFF3F8F5,     // background
                0xFF14201B,     // onBackground
                0xFF4E6358,     // textSecondary
                0xFF718278,     // textDisabled
                0xFFFFFFFF,     // surface
                0xFF14201B,     // onSurface
                0xFFE8F0EC,     // surfaceHigh
                0xFF14201B,     // onSurfaceHigh
                0xFFC7D8CF,     // outline
                0xFFDCE8E1,     // divider
                0xFF137A4C,     // primary
                0xFFFFFFFF,     // onPrimary
                0xFFD7F0E2,     // primaryContainer
                0xFFB42318,     // error
                0xFF137A4C,     // success
                0xFF9A6700,     // warning
                0xFFFFFFFF,     // cardRest
                0xFFE4F1E9,     // cardHeld
                0xFF137A4C,     // cardStroke
                0xFF137A4C,     // pillFill
                0xFF137A4C,     // pillStroke
                0xFFFFFFFF,     // pillText
                0xFFE8F0EC,     // pillFillDisabled
                0xFFDCE8E1,     // pillStrokeDisabled
                0xFF718278,     // pillTextDisabled
                0xFF137A4C,     // switchOnTrack
                0xFFFFFFFF,     // switchOnThumb
                0xFFD4E1DA,     // switchOffTrack
                0xFFFFFFFF,     // switchOffThumb
                0xFFDCE8E1,     // progressTrack
                0xFF137A4C,     // progressFill
                0xFFC9D9D0,     // progressFillSettled
                0xFF14201B,     // progressLabel
                0xFF7B8E83,     // progressLabelSettled
                0xFFF3F8F5,     // fadeColor
                0xFFF3F8F5,     // barBackground
                0xFFF8FBF9,     // popupBackground
                0xFF14201B,     // rowText
                0xFF4E6358      // rowTextDim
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
