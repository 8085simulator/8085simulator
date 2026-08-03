import java.awt.AlphaComposite;
import java.awt.Graphics2D;

/**
 * Centralizes all animation timing constants and easing functions.
 * No animation parameter should ever be hardcoded in UI code.
 * Always access through ThemeManager.animation().
 * 
 * This replaces the old standalone AnimationUtils class.
 */
public class AnimationManager {

    // --- Duration Constants (milliseconds) ---
    public final int SPLASH_DURATION = 2000;
    public final int FADE_IN_FAST = 150;
    public final int FADE_IN_NORMAL = 300;
    public final int FADE_IN_SLOW = 500;
    public final int FADE_OUT_FAST = 150;
    public final int FADE_OUT_NORMAL = 300;
    public final int TRANSITION_DURATION = 250;
    public final int TOOLTIP_DELAY = 500;
    public final int RIPPLE_DURATION = 400;

    // --- Frame Rate ---
    public final int FPS = 60;
    public final int FRAME_DELAY_MS = 1000 / FPS;

    // --- Scale Factors ---
    public final float SPLASH_SCALE_START = 0.85f;
    public final float SPLASH_SCALE_END = 1.0f;
    public final float HOVER_SCALE = 1.05f;
    public final float PRESS_SCALE = 0.97f;

    // --- Splash Phase Timing (ms) ---
    public final int SPLASH_PHASE1_END = 400;
    public final int SPLASH_PHASE2_START = 400;
    public final int SPLASH_PHASE2_DURATION = 500;
    public final int SPLASH_PHASE3_START = 1000;
    public final int SPLASH_PHASE3_END = 1800;
    public final int SPLASH_FADEOUT_START = 1800;

    // --- Corner Radius ---
    public final int CORNER_RADIUS_SMALL = 4;
    public final int CORNER_RADIUS_MEDIUM = 8;
    public final int CORNER_RADIUS_LARGE = 12;
    public final int CORNER_RADIUS_XLARGE = 16;

    // --- Spacing ---
    public final int SPACING_XS = 4;
    public final int SPACING_SM = 8;
    public final int SPACING_MD = 12;
    public final int SPACING_LG = 16;
    public final int SPACING_XL = 24;
    public final int SPACING_XXL = 32;

    // --- Border Width ---
    public final int BORDER_THIN = 1;
    public final int BORDER_MEDIUM = 2;
    public final int BORDER_THICK = 3;

    // ========== Easing Functions ==========

    /**
     * Cubic ease-in-out for smooth, professional motion.
     */
    public float easeInOut(float t) {
        t = clamp(t);
        return t < 0.5f ? 4 * t * t * t : 1 - (float) Math.pow(-2 * t + 2, 3) / 2;
    }

    /**
     * Quadratic ease-out for decelerating motion.
     */
    public float easeOut(float t) {
        t = clamp(t);
        return t * (2 - t);
    }

    /**
     * Quadratic ease-in for accelerating motion.
     */
    public float easeIn(float t) {
        t = clamp(t);
        return t * t;
    }

    /**
     * Elastic overshoot easing (for playful bounce effects).
     */
    public float easeOutBack(float t) {
        t = clamp(t);
        float c1 = 1.70158f;
        float c3 = c1 + 1;
        return 1 + c3 * (float) Math.pow(t - 1, 3) + c1 * (float) Math.pow(t - 1, 2);
    }

    /**
     * Linear interpolation between two values.
     */
    public float lerp(float a, float b, float t) {
        return a + (b - a) * clamp(t);
    }

    /**
     * Sets alpha composite on a Graphics2D context.
     */
    public void setAlpha(Graphics2D g2d, float alpha) {
        alpha = clamp(alpha);
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
    }

    private float clamp(float t) {
        return Math.max(0.0f, Math.min(1.0f, t));
    }
}
