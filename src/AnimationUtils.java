import java.awt.AlphaComposite;
import java.awt.Graphics2D;

/**
 * Backward-compatible shim that delegates to ThemeManager.animation().
 * Existing code that references AnimationUtils will continue to compile.
 * New code should use ThemeManager.animation() directly.
 */
public class AnimationUtils {
    
    public static void setAlpha(Graphics2D g2d, float alpha) {
        ThemeManager.animation().setAlpha(g2d, alpha);
    }

    public static float easeInOut(float t) {
        return ThemeManager.animation().easeInOut(t);
    }
    
    public static float easeOut(float t) {
        return ThemeManager.animation().easeOut(t);
    }
}
