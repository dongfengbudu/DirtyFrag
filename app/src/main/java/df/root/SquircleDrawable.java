package df.root;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/**
 * The silhouette Miuix actually draws, in a Drawable the framework views can use.
 *
 * <p>A rounded rectangle is not what Miuix cards and buttons look like: they use a
 * superellipse ("squircle"), whose corners leave the straight edge earlier and turn more
 * gently, so the shape reads as a continuous surface instead of a rectangle with its
 * corners bitten off. The geometry here is the same one miuix-squircle's
 * {@code Path.addSquircleRect} builds - the corner tile is {@code radius * 1.1} and the
 * cubic handles sit at {@code tile * (1 - 0.643)} - so a card drawn by this class has the
 * same outline as a Compose {@code Card} beside it.
 *
 * <p>Only what this app draws is supported: a solid fill and an optional hairline stroke.
 * That is the whole of what a Miuix card and a Miuix button are made of.
 */
final class SquircleDrawable extends Drawable {

    /** Corner-tile size as a multiple of the corner radius: 1.1 is Miuix's continuous corner. */
    private static final float EXTENSION = 1.1f;
    /** Cubic handle ratio. Must match miuix-squircle's SQUIRCLE_CONTROL. */
    private static final float CONTROL = 0.643f;

    private final Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();

    private float cornerRadius;
    private boolean strokeEnabled;

    SquircleDrawable(float cornerRadius, int fillColor) {
        this.cornerRadius = cornerRadius;
        fillPaint.setStyle(Paint.Style.FILL);
        fillPaint.setColor(fillColor);
        strokePaint.setStyle(Paint.Style.STROKE);
        strokePaint.setColor(fillColor);
        strokePaint.setStrokeWidth(0f);
    }

    void setFillColor(int color) {
        fillPaint.setColor(color);
        invalidateSelf();
    }

    void setCornerRadius(float px) {
        cornerRadius = px;
        invalidateSelf();
    }

    void setStroke(int widthPx, int color) {
        strokeEnabled = widthPx > 0;
        strokePaint.setStrokeWidth(widthPx);
        strokePaint.setColor(color);
        invalidateSelf();
    }

    @Override
    protected void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        rebuild(bounds.width(), bounds.height());
    }

    /** The same four cubic corners {@code addSquircleRect} appends, as a closed path. */
    private void rebuild(float w, float h) {
        path.reset();
        if (w <= 0f || h <= 0f) return;

        float halfMin = Math.min(w, h) * 0.5f;
        float tile = Math.max(0f, cornerRadius * EXTENSION);
        tile = Math.min(tile, halfMin);
        if (tile <= 0f) {
            path.addRect(0f, 0f, w, h, Path.Direction.CW);
            return;
        }
        float handle = tile * (1f - CONTROL);
        // A stroke is centred on the path, so half of it would fall outside the bounds and
        // be clipped. Inset by that half so the hairline stays whole.
        float inset = strokeEnabled ? strokePaint.getStrokeWidth() * 0.5f : 0f;
        float l = inset, t = inset, r = w - inset, b = h - inset;
        if (r <= l || b <= t) return;

        path.moveTo(l + tile, t);
        path.lineTo(r - tile, t);
        path.cubicTo(r - handle, t, r, t + handle, r, t + tile);
        path.lineTo(r, b - tile);
        path.cubicTo(r, b - handle, r - handle, b, r - tile, b);
        path.lineTo(l + tile, b);
        path.cubicTo(l + handle, b, l, b - handle, l, b - tile);
        path.lineTo(l, t + tile);
        path.cubicTo(l, t + handle, l + handle, t, l + tile, t);
        path.close();
    }

    @Override
    public void draw(Canvas canvas) {
        if (path.isEmpty()) return;
        canvas.drawPath(path, fillPaint);
        if (strokeEnabled && strokePaint.getStrokeWidth() > 0f) {
            canvas.drawPath(path, strokePaint);
        }
    }

    /**
     * Colour hooks so {@code View.setBackgroundTintList} keeps working. Miuix surfaces are
     * tinted by role rather than swapped out, and several call sites in MainActivity
     * animate a chip between two roles - repainting the fill is exactly what they mean.
     */
    @Override
    public void setTintList(android.content.res.ColorStateList tint) {
        if (tint != null) {
            fillPaint.setColor(tint.getDefaultColor());
            invalidateSelf();
        }
    }

    @Override
    public void setTintMode(android.graphics.PorterDuff.Mode tintMode) {
        // A single flat colour is all a Miuix surface carries; SRC_IN is the only mode
        // that describes filling it, so the mode itself has nothing to change.
    }

    @Override
    public void setAlpha(int alpha) {
        fillPaint.setAlpha(alpha);
        strokePaint.setAlpha(alpha);
        invalidateSelf();
    }

    @Override
    public void setColorFilter(ColorFilter colorFilter) {
        fillPaint.setColorFilter(colorFilter);
        strokePaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override
    public int getOpacity() {
        return PixelFormat.TRANSLUCENT;
    }
}
