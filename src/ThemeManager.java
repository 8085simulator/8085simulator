import java.awt.Window;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * ThemeManager is the single entry point for all theming in Aura Studio.
 *
 * Usage:
 *   ThemeManager.init();                   // Call once at startup
 *   ThemeManager.colors().accentPrimary    // Access a color token
 *   ThemeManager.fonts().bodyRegular       // Access a font
 *   ThemeManager.icons().appLogo(32)       // Access a scaled icon
 *   ThemeManager.animation().easeInOut(t)  // Use an easing function
 *   ThemeManager.setTheme(Theme.LIGHT);    // Switch themes at runtime
 *
 * All windows automatically inherit the active theme via FlatLaf.
 */
public class ThemeManager {

    // ========== Theme Enum ==========
    public enum Theme {
        DARK, LIGHT
    }

    // ========== Singleton State ==========
    private static Theme currentTheme = Theme.DARK;
    private static ColorPalette colorPalette;
    private static FontManager fontManager;
    private static IconManager iconManager;
    private static AnimationManager animationManager;
    private static final List<Runnable> themeChangeListeners = new ArrayList<>();

    // ========== Initialization ==========

    /**
     * Initializes the theme engine. Must be called once before any UI is created.
     * Typically called from Launcher.main() before the splash screen.
     */
    public static void init() {
        init(Theme.DARK);
    }

    /**
     * Initializes the theme engine with a specific starting theme.
     */
    public static void init(Theme theme) {
        currentTheme = theme;
        applyLookAndFeel();
        colorPalette = createPalette(theme);
        fontManager = new FontManager();
        iconManager = new IconManager();
        animationManager = new AnimationManager();
        applyUIDefaults();
    }

    // ========== Accessors ==========

    public static ColorPalette colors() {
        if (colorPalette == null) init();
        return colorPalette;
    }

    public static FontManager fonts() {
        if (fontManager == null) init();
        return fontManager;
    }

    public static IconManager icons() {
        if (iconManager == null) init();
        return iconManager;
    }

    public static AnimationManager animation() {
        if (animationManager == null) init();
        return animationManager;
    }

    public static Theme currentTheme() {
        return currentTheme;
    }

    public static boolean isDark() {
        return currentTheme == Theme.DARK;
    }

    // ========== Theme Switching ==========

    /**
     * Switches the entire application theme at runtime.
     * All open windows are automatically refreshed.
     */
    public static void setTheme(Theme theme) {
        if (theme == currentTheme) return;
        currentTheme = theme;
        applyLookAndFeel();
        colorPalette = createPalette(theme);
        iconManager.clearCache();
        applyUIDefaults();
        refreshAllWindows();
        notifyListeners();
    }

    /**
     * Toggles between DARK and LIGHT themes.
     */
    public static void toggleTheme() {
        setTheme(currentTheme == Theme.DARK ? Theme.LIGHT : Theme.DARK);
    }

    // ========== Listener Support ==========

    /**
     * Registers a callback to be invoked whenever the theme changes.
     * Useful for components that need to repaint custom graphics.
     */
    public static void addThemeChangeListener(Runnable listener) {
        themeChangeListeners.add(listener);
    }

    public static void removeThemeChangeListener(Runnable listener) {
        themeChangeListeners.remove(listener);
    }

    // ========== Internal ==========

    private static ColorPalette createPalette(Theme theme) {
        switch (theme) {
            case LIGHT: return ColorPalette.light();
            case DARK:
            default:    return ColorPalette.dark();
        }
    }

    private static void applyLookAndFeel() {
        try {
            if (currentTheme == Theme.DARK) {
                com.formdev.flatlaf.FlatDarkLaf.setup();
            } else {
                com.formdev.flatlaf.FlatLightLaf.setup();
            }
        } catch (Exception ex) {
            System.err.println("ThemeManager: Failed to apply FlatLaf: " + ex);
        }
    }

    /**
     * Pushes theme tokens into UIManager defaults so that standard Swing
     * components (menus, tooltips, scrollbars, etc.) automatically inherit them.
     */
    private static void applyUIDefaults() {
        if (colorPalette == null || fontManager == null) return;

        UIManager.put("Panel.background", colorPalette.bgPrimary);
        UIManager.put("TextField.background", colorPalette.bgSecondary);
        UIManager.put("TextArea.background", colorPalette.editorBg);
        UIManager.put("Table.background", colorPalette.tableBg);
        UIManager.put("Table.alternateRowColor", colorPalette.tableAltRow);
        UIManager.put("TableHeader.background", colorPalette.tableHeader);
        UIManager.put("Table.selectionBackground", colorPalette.tableSelection);
        UIManager.put("TabbedPane.selectedBackground", colorPalette.bgElevated);
        UIManager.put("ScrollBar.track", colorPalette.scrollTrack);
        UIManager.put("ScrollBar.thumb", colorPalette.scrollThumb);
        UIManager.put("MenuBar.background", colorPalette.menuBg);
        UIManager.put("Menu.background", colorPalette.menuBg);
        UIManager.put("MenuItem.background", colorPalette.menuBg);
        UIManager.put("MenuItem.selectionBackground", colorPalette.menuHover);
        UIManager.put("ToolBar.background", colorPalette.toolbarBg);
        UIManager.put("Button.default.background", colorPalette.accentPrimary);
        UIManager.put("Button.default.foreground", colorPalette.textInverse);
        UIManager.put("Component.focusColor", colorPalette.borderFocused);
        UIManager.put("Component.borderColor", colorPalette.borderDefault);

        // Fonts
        UIManager.put("defaultFont", fontManager.bodyRegular);

        // Corner rounding (FlatLaf specific)
        UIManager.put("Button.arc", animationManager != null ? animationManager.CORNER_RADIUS_MEDIUM : 8);
        UIManager.put("Component.arc", animationManager != null ? animationManager.CORNER_RADIUS_MEDIUM : 8);
        UIManager.put("TextComponent.arc", animationManager != null ? animationManager.CORNER_RADIUS_SMALL : 4);
    }

    /**
     * Refreshes the component tree of every open window so theme changes
     * propagate without requiring a restart.
     */
    private static void refreshAllWindows() {
        for (Window window : Window.getWindows()) {
            SwingUtilities.updateComponentTreeUI(window);
            window.repaint();
        }
    }

    private static void notifyListeners() {
        for (Runnable listener : themeChangeListeners) {
            try {
                listener.run();
            } catch (Exception e) {
                System.err.println("ThemeManager: Listener error: " + e);
            }
        }
    }
}
