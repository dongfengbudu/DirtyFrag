package df.root;

/**
 * The Miuix metrics this app's Java views draw with, as numbers rather than literals
 * scattered through five classes. Every value is taken from miuix-ui 0.9.4's own defaults,
 * so a card and a button here sit on the same grid as the Compose settings screen:
 *
 * <ul>
 *   <li>{@code CardDefaults.CornerRadius} = 16dp, drawn as a squircle</li>
 *   <li>{@code ButtonDefaults} = 40dp visual height, 48dp touch target, 16dp corner, 58dp min width</li>
 *   <li>{@code DividerDefaults.Thickness} = 0.75dp</li>
 *   <li>{@code TextStyles.footnote1} = 13sp, {@code button} = 17sp</li>
 * </ul>
 *
 * <p>The rest of the ramp lives in activity_main.xml, where the framework's own views read
 * it: headline1 17sp for a row's title, body2 14sp for its summary, title3 20sp for the
 * bar's title, 16dp for a row's inside margin. Duplicating those here as Java constants
 * nobody reads would only invite the two copies to drift.
 */
final class MiuixSpec {

    private MiuixSpec() {}

    /** CardDefaults.CornerRadius. */
    static final float CARD_RADIUS_DP = 16f;

    /** ButtonDefaults.CornerRadius. */
    static final float BUTTON_RADIUS_DP = 16f;
    /** Minimum touch target for the main action and its paired launcher. */
    static final float BUTTON_HEIGHT_DP = 48f;
    /** ButtonDefaults.MinWidth - a pill narrower than this is not a Miuix button. */
    static final float BUTTON_MIN_WIDTH_DP = 58f;

    /** DividerDefaults.Thickness, also the hairline a lifted card is outlined with. */
    static final float DIVIDER_DP = 0.75f;

    /** TextStyles.footnote1 - the progress bar's labels. */
    static final float TEXT_FOOTNOTE1_SP = 13f;
    /** TextStyles.button - a button's label. */
    static final float TEXT_BUTTON_SP = 17f;
}
