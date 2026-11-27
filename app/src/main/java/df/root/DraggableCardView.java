package df.root;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/**
 * A Miuix card that lives inside a CardStackLayout. It owns nothing but looks: the rest
 * and lifted fills, the slight black-out of the cards that are NOT being moved, and the
 * small shrink of the cards that have to give up their slot. There is no handle to grab:
 * hold anywhere on the card and it lifts, the way a home screen icon does.
 *
 * <p>The silhouette is a squircle, not a rounded rectangle. Miuix's own cards are drawn
 * with miuix-squircle at a 16dp corner radius, and a 26dp circular corner next to one of
 * them reads as a different design language - which is what it was: this used to be a
 * OneUI card. {@link SquircleDrawable} reproduces that path exactly, so a card here and a
 * {@code Card} in the Compose settings screen have the same outline.
 *
 * <p>The gesture belongs to CardStackLayout, which is why this class only answers "what
 * should I look like?". The lifted look arrives with the lift and leaves with the
 * selection; it is deliberately not faded in first, because a highlight that starts
 * animating the moment the finger lands looks like a glitch and says nothing about which
 * card is about to move.
 */
public class DraggableCardView extends FrameLayout {

    private static final int REST_BG = 0xFF242424, HELD_BG = 0xFF3A3A3C;
    private static final int HELD_STROKE = 0xFFFFFFFF;
    /** How far the lifted card floats above the stack. */
    private static final float LIFT_Z_DP = 18f;
    /** "Slight black out" of the cards that are not being moved (VIS1.6). */
    private static final float DIM_ALPHA = 0.42f;
    /** Cards that make room shrink a little in every axis (VIS3.1). */
    private static final float PUSHED_SCALE = 0.94f;
    private static final long VISUAL_MS = 150;

    private final SquircleDrawable shape;
    private final float density;
    private final int maxStroke;
    private final float liftZ;
    private final float radius;

    private int strokeColor = HELD_STROKE;
    private int strokeWidth;
    /** The fills the current theme wants, so setHeld() recolours into them rather than
     *  into the shipped dark pair. See applyPalette. */
    private int restBg = REST_BG;
    private int heldBg = HELD_BG;

    private boolean held, dimmed, pushed;
    private boolean hideable = true;

    public DraggableCardView(Context context) {
        this(context, null);
    }

    public DraggableCardView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public DraggableCardView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        density = context.getResources().getDisplayMetrics().density;
        maxStroke = Math.max(1, (int) (MiuixSpec.DIVIDER_DP * density * 2));
        liftZ = LIFT_Z_DP * density;

        // CardDefaults.CornerRadius, unless the layout asks for something else.
        float r = MiuixSpec.CARD_RADIUS_DP * density;
        int    bg = REST_BG;
        int    sw = 0;
        int    sc = HELD_STROKE;
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.DraggableCardView);
            bg     = a.getColor(R.styleable.DraggableCardView_cardBackgroundColor, bg);
            r      = a.getDimension(R.styleable.DraggableCardView_cardCornerRadius, r);
            sw     = a.getDimensionPixelSize(R.styleable.DraggableCardView_strokeWidth, sw);
            sc     = a.getColor(R.styleable.DraggableCardView_strokeColor, sc);
            a.recycle();
        }
        radius = r;

        shape = new SquircleDrawable(radius, bg);
        strokeColor = sc;
        strokeWidth = sw;
        shape.setStroke(strokeWidth, strokeColor);
        super.setBackground(shape);
    }

    /** Held = lifted card: shaded fill + hairline outline (VIS1.3). */
    public void setHeld(boolean held) {
        if (this.held == held) return;
        this.held = held;
        shape.setFillColor(held ? heldBg : restBg);
        strokeWidth = held ? maxStroke : 0;
        shape.setStroke(strokeWidth, strokeColor);
        setTranslationZ(held ? liftZ : 0f);
        invalidate();
    }

    /**
     * Repaint this card in a theme's colours. The rest and held fills are kept, because
     * setHeld() runs long after this and would otherwise put the shipped dark grey back
     * the moment a card is picked up.
     */
    public void applyPalette(ThemePalette p) {
        restBg = p.cardRest;
        heldBg = p.cardHeld;
        strokeColor = p.cardStroke;
        shape.setFillColor(held ? heldBg : restBg);
        shape.setStroke(strokeWidth, strokeColor);
        invalidate();
    }

    public boolean isHeld() {
        return held;
    }

    /** Slight black-out so the lifted card reads as the selection (VIS1.6). */
    public void setDimmed(boolean dimmed) {
        if (this.dimmed == dimmed) return;
        this.dimmed = dimmed;
        animate().alpha(dimmed ? DIM_ALPHA : 1f).setDuration(VISUAL_MS).start();
    }

    /** Cards pushed out of the slot shrink a touch, then bounce back. */
    public void setPushed(boolean pushed) {
        if (this.pushed == pushed) return;
        this.pushed = pushed;
        float s = pushed ? PUSHED_SCALE : 1f;
        animate().scaleX(s).scaleY(s).setDuration(VISUAL_MS).start();
    }

    /** The SU Manager card moves but can never be hidden. */
    public boolean isHideable() {
        return hideable;
    }

    public void setHideable(boolean hideable) {
        this.hideable = hideable;
    }

    /** Kept for parity with MaterialCardView in case a card ever wants its own colour. */
    public void setCardBackgroundColor(int color) {
        restBg = color;
        if (!held) shape.setFillColor(color);
        invalidate();
    }

    public void setStrokeColor(ColorStateList colors) {
        if (colors == null) return;
        strokeColor = colors.getColorForState(getDrawableState(), strokeColor);
        shape.setStroke(strokeWidth, strokeColor);
        invalidate();
    }

    public void setStrokeWidth(int px) {
        strokeWidth = px;
        shape.setStroke(strokeWidth, strokeColor);
        invalidate();
    }

    /** CardDefaults.CornerRadius in pixels - what the layout should be using. */
    public float squircleRadiusPx() {
        return radius;
    }
}
