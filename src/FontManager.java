import java.awt.Font;
import java.awt.GraphicsEnvironment;

/**
 * Centralizes all font definitions for the application.
 * No component should ever instantiate its own Font inline.
 * Always access fonts through ThemeManager.fonts().
 */
public class FontManager {

    // --- Font Family Names ---
    public final String primaryFamily;
    public final String monoFamily;
    public final String displayFamily;

    // --- Predefined Font Instances ---
    public final Font displayLarge;    // Splash screen titles, hero text
    public final Font displayMedium;   // Dialog headers
    public final Font headingLarge;    // Section headers
    public final Font headingMedium;   // Sub-section headers
    public final Font headingSmall;    // Panel titles
    public final Font bodyLarge;       // Prominent body text
    public final Font bodyRegular;     // Standard body text
    public final Font bodySmall;       // Secondary information
    public final Font caption;         // Labels, hints
    public final Font monoRegular;     // Code editor
    public final Font monoSmall;       // Disassembler, hex view
    public final Font buttonFont;      // Buttons
    public final Font menuFont;        // Menu items
    public final Font statusFont;      // Status bar
    public final Font tabFont;         // Tab labels

    public FontManager() {
        // Resolve available font families with fallbacks
        this.primaryFamily = resolveFamily("Segoe UI", "Inter", "Helvetica Neue", "SansSerif");
        this.monoFamily = resolveFamily("JetBrains Mono", "Cascadia Code", "Consolas", "Monospaced");
        this.displayFamily = resolveFamily("Segoe UI", "Inter", "Helvetica Neue", "SansSerif");

        // Display tier
        this.displayLarge = new Font(displayFamily, Font.BOLD, 28);
        this.displayMedium = new Font(displayFamily, Font.BOLD, 22);

        // Heading tier
        this.headingLarge = new Font(primaryFamily, Font.BOLD, 18);
        this.headingMedium = new Font(primaryFamily, Font.BOLD, 15);
        this.headingSmall = new Font(primaryFamily, Font.BOLD, 13);

        // Body tier
        this.bodyLarge = new Font(primaryFamily, Font.PLAIN, 14);
        this.bodyRegular = new Font(primaryFamily, Font.PLAIN, 12);
        this.bodySmall = new Font(primaryFamily, Font.PLAIN, 11);

        // Caption
        this.caption = new Font(primaryFamily, Font.PLAIN, 10);

        // Monospace tier
        this.monoRegular = new Font(monoFamily, Font.PLAIN, 13);
        this.monoSmall = new Font(monoFamily, Font.PLAIN, 11);

        // UI element fonts
        this.buttonFont = new Font(primaryFamily, Font.PLAIN, 12);
        this.menuFont = new Font(primaryFamily, Font.PLAIN, 12);
        this.statusFont = new Font(primaryFamily, Font.PLAIN, 11);
        this.tabFont = new Font(primaryFamily, Font.PLAIN, 12);
    }

    /**
     * Attempts to resolve the first available font family from the system.
     */
    private String resolveFamily(String... candidates) {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        String[] available = ge.getAvailableFontFamilyNames();
        java.util.Set<String> familySet = new java.util.HashSet<>(java.util.Arrays.asList(available));

        for (String candidate : candidates) {
            if (familySet.contains(candidate)) {
                return candidate;
            }
        }
        return candidates[candidates.length - 1]; // Last is always the logical fallback
    }

    /**
     * Derives a font variant from an existing font.
     */
    public Font derive(Font base, int style, float size) {
        return base.deriveFont(style, size);
    }
}
