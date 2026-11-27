package df.root;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

/**
 * OneUI-style bottom fade. Draws a LinearGradient with explicit positions
 * so the curve can be aggressive (steep late falloff) while still starting
 * at fully transparent - no visible seam at the top edge.
 *
 * <p>The gradient fades into the window background, so it is built from the theme's
 * background colour rather than from black: on the light ramp a black fade would paint
 * a grey smudge across the bottom of the log.
 */
public class BottomFadeView extends View {

    private final Paint paint = new Paint();

    // Fade curve: nothing at all for the first half, then a long easy slope -
    // 25% at half way, 60% at three quarters, solid only in the last tenth.
    private static final float[] POSITIONS = {0f, 0.50f, 0.72f, 0.93f, 1f};
    private static final int[] ALPHAS = {0x00, 0x40, 0x99, 0xFF, 0xFF};

    private int fadeColor = 0xFF000000;

    public BottomFadeView(Context context) {
        super(context);
    }

    public BottomFadeView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public BottomFadeView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /** The colour the gradient fades into: the theme's window background. */
    public void applyPalette(ThemePalette p) {
        fadeColor = p.fadeColor;
        rebuildShader();
    }

    private void rebuildShader() {
        int h = getHeight();
        if (h <= 0) return;
        int[] colors = new int[ALPHAS.length];
        for (int i = 0; i < ALPHAS.length; i++) {
            colors[i] = (ALPHAS[i] << 24) | (fadeColor & 0x00FFFFFF);
        }
        paint.setShader(new LinearGradient(0, 0, 0, h, colors, POSITIONS, Shader.TileMode.CLAMP));
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldW, int oldH) {
        super.onSizeChanged(w, h, oldW, oldH);
        rebuildShader();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawRect(0, 0, getWidth(), getHeight(), paint);
    }
}
