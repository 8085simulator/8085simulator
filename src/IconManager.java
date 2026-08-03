import java.awt.Image;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;

/**
 * Centralizes all icon loading and caching for the application.
 * Provides size variants and lazy caching to avoid redundant I/O.
 * Always access icons through ThemeManager.icons().
 */
public class IconManager {

    // Standard icon sizes
    public static final int SIZE_SMALL = 16;
    public static final int SIZE_MEDIUM = 24;
    public static final int SIZE_LARGE = 32;
    public static final int SIZE_XLARGE = 48;
    public static final int SIZE_SPLASH = 115;

    // Cache: "path@size" -> Image
    private final Map<String, Image> cache = new HashMap<>();

    /**
     * Returns the application logo at a given size.
     */
    public Image appLogo(int size) {
        return getScaled(Branding.LOGO_PATH, size);
    }

    /**
     * Returns the application logo at its native resolution (no scaling).
     */
    public Image appLogoNative() {
        return getCached(Branding.LOGO_PATH);
    }

    /**
     * Returns a scaled ImageIcon for use in Swing components (JLabel, JButton, etc.)
     */
    public ImageIcon appLogoIcon(int size) {
        Image img = appLogo(size);
        return img != null ? new ImageIcon(img) : null;
    }

    /**
     * Loads and caches an image from the classpath at its original size.
     */
    public Image getCached(String path) {
        return cache.computeIfAbsent(path, p -> ResourceLoader.loadImage(p));
    }

    /**
     * Loads an image from the classpath and scales to the target dimension.
     * Maintains a cache per path+size combination.
     */
    public Image getScaled(String path, int size) {
        String key = path + "@" + size;
        return cache.computeIfAbsent(key, k -> {
            Image base = getCached(path);
            if (base != null) {
                return base.getScaledInstance(size, size, Image.SCALE_SMOOTH);
            }
            return null;
        });
    }

    /**
     * Returns a scaled ImageIcon for any path.
     */
    public ImageIcon getIcon(String path, int size) {
        Image img = getScaled(path, size);
        return img != null ? new ImageIcon(img) : null;
    }

    /**
     * Clears the icon cache (useful on theme switch or resource reload).
     */
    public void clearCache() {
        cache.clear();
    }
}
