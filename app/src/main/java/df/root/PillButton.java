package df.root;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.widget.Button;
import android.widget.TextView;

/**
 * A Miuix button, as a framework view.
 *
 * <p>Miuix's {@code Button} is a squircle-filled capsule: {@code ButtonDefaults} give it a
 * 40dp minimum height, a 16dp corner radius drawn with miuix-squircle, 16/13dp inside
 * margin and a 17sp label. This class draws exactly that, with {@link SquircleDrawable} for
 * the silhouette and a content-less RippleDrawable in the foreground for the press
 * highlight - so the fill stays a shape this class can recolour, and the ripple is masked
 * to the same squircle instead of spilling past it.
 *
 * <p>It extends TextView, not Button: a framework Button arrives with the platform's own
 * button style, and OneUI's style installs a background of its own behind our back.
 * TextView carries no default style, so the only background this view owns is ours;
 * getAccessibilityClassName keeps TalkBack reading it as a button.
 *
 * <p>The radius is fixed at 16dp rather than half the height: a Miuix button is a squircle
 * rectangle, not a stadium, so the same view stays a button as MainActivity animates its
 * width.
 */
public class PillButton extends TextView {

    private static final int   DEFAULT_FILL   = 0xFF19C37D;
    private static final int   DEFAULT_STROKE = 0xFF19C37D;
    /** The theme's press wash, inlined because there is no Material theme here. */
    private static final int   RIPPLE         = 0x4DFFFFFF;
    private static final float STROKE_DP      = 0f;

    private SquircleDrawable fill;
    private final float radius;
    private ColorStateList pendingTint;
    private int strokeColor = DEFAULT_STROKE;
    private int strokeWidth;

    public PillButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        float density = context.getResources().getDisplayMetrics().density;

        // The behaviour a framework Button gave for free, now spelled out: centred text
        // that is not shouted in caps, a view that clicks and takes focus, and no
        // state-list animator moving elevation behind our back.
        setAllCaps(false);
        setStateListAnimator(null);
        setGravity(Gravity.CENTER);
        setClickable(true);
        setFocusable(true);

        // The type ramp: Miuix's Button text style is 17sp.
        setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, MiuixSpec.TEXT_BUTTON_SP);

        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.PillButton);
        strokeWidth = a.getDimensionPixelSize(R.styleable.PillButton_strokeWidth,
                (int) (STROKE_DP * density + 0.5f));
        strokeColor = a.getColor(R.styleable.PillButton_strokeColor, DEFAULT_STROKE);
        // ButtonDefaults.CornerRadius. A layout may override it, but 16dp is the spec.
        radius = a.getDimension(R.styleable.PillButton_cornerRadius,
                MiuixSpec.BUTTON_RADIUS_DP * density);
        a.recycle();

        fill = new SquircleDrawable(radius, DEFAULT_FILL);
        fill.setStroke(strokeWidth, strokeColor);
        super.setBackground(fill);

        // The layout's android:backgroundTint has already been installed on the view by
        // the time this runs, and a tint in SRC_IN replaces whatever colour the shape
        // underneath carries - every recolour made afterwards is painted straight over.
        // The shape owns the fill and the stroke, so the view-side tint is dropped.
        super.setBackgroundTintList(null);

        // The press highlight lives in the FOREGROUND as a ripple with no content of its
        // own, so the fill stays a shape this class can recolour at will.
        super.setForeground(new RippleDrawable(
                ColorStateList.valueOf(RIPPLE), null, stencil(radius)));

        if (pendingTint != null) applyTint(pendingTint);
        setStrokeColor(ColorStateList.valueOf(strokeColor));

        // ButtonDefaults.MinHeight / MinWidth, so the layout's height is only a hint.
        setMinHeight((int) (MiuixSpec.BUTTON_HEIGHT_DP * density));
        setMinWidth((int) (MiuixSpec.BUTTON_MIN_WIDTH_DP * density));
    }

    /** The theme's default pill: filled with primary, on-primary label. */
    public void applyPalette(ThemePalette p) {
        strokeColor = p.pillStroke;
        if (fill != null) {
            fill.setFillColor(p.pillFill);
            fill.setStroke(strokeWidth, strokeColor);
            invalidate();
        }
        setTextColor(p.pillText);
        super.setForeground(new RippleDrawable(
                ColorStateList.valueOf(p.dark ? RIPPLE : 0x332E2E33), null, stencil(radius)));
    }

    /** TalkBack should still hear a button, not a label. */
    @Override
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    /** The hairline belongs to the SquircleDrawable this class draws. */
    public void setStrokeColor(ColorStateList colors) {
        if (colors == null) return;
        strokeColor = colors.getColorForState(getDrawableState(), Color.TRANSPARENT);
        if (fill != null) {
            fill.setStroke(strokeWidth, strokeColor);
            invalidate();
        }
    }

    /** Fill colour, which is what setBackgroundTintList has always meant here. */
    @Override
    public void setBackgroundTintList(ColorStateList tint) {
        if (fill == null) { pendingTint = tint; return; }
        applyTint(tint);
    }

    private void applyTint(ColorStateList tint) {
        if (tint == null || fill == null) return;
        fill.setFillColor(tint.getColorForState(getDrawableState(), DEFAULT_FILL));
        invalidate();
    }

    /**
     * The ripple's stencil: the same squircle, painted opaque white because only its alpha
     * counts. It exists so the ripple is clipped to the button without being the button's
     * own fill.
     */
    private static SquircleDrawable stencil(float radius) {
        SquircleDrawable mask = new SquircleDrawable(radius, Color.WHITE);
        return mask;
    }
}
