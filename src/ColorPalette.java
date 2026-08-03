import java.awt.Color;

/**
 * Defines all application colors for each supported theme.
 * No color should ever be hardcoded in any form or component.
 * Always access colors through ThemeManager.colors().
 */
public class ColorPalette {

    // --- Background Hierarchy ---
    public final Color bgPrimary;
    public final Color bgSecondary;
    public final Color bgTertiary;
    public final Color bgElevated;
    public final Color bgOverlay;

    // --- Text ---
    public final Color textPrimary;
    public final Color textSecondary;
    public final Color textMuted;
    public final Color textInverse;
    public final Color textLink;

    // --- Accent / Brand ---
    public final Color accentPrimary;
    public final Color accentHover;
    public final Color accentPressed;
    public final Color accentMuted;

    // --- Semantic ---
    public final Color success;
    public final Color warning;
    public final Color error;
    public final Color info;

    // --- Borders ---
    public final Color borderDefault;
    public final Color borderSubtle;
    public final Color borderFocused;

    // --- Component-Specific ---
    public final Color editorBg;
    public final Color editorGutter;
    public final Color editorLineHighlight;
    public final Color editorSelection;

    public final Color tableBg;
    public final Color tableAltRow;
    public final Color tableHeader;
    public final Color tableSelection;

    public final Color toolbarBg;
    public final Color statusBarBg;
    public final Color menuBg;
    public final Color menuHover;

    public final Color splashBg;
    public final Color splashText;
    public final Color splashGlow;

    public final Color scrollTrack;
    public final Color scrollThumb;

    // --- Shadow (alpha-based) ---
    public final Color shadowLight;
    public final Color shadowMedium;
    public final Color shadowHeavy;

    private ColorPalette(Builder b) {
        this.bgPrimary = b.bgPrimary;
        this.bgSecondary = b.bgSecondary;
        this.bgTertiary = b.bgTertiary;
        this.bgElevated = b.bgElevated;
        this.bgOverlay = b.bgOverlay;
        this.textPrimary = b.textPrimary;
        this.textSecondary = b.textSecondary;
        this.textMuted = b.textMuted;
        this.textInverse = b.textInverse;
        this.textLink = b.textLink;
        this.accentPrimary = b.accentPrimary;
        this.accentHover = b.accentHover;
        this.accentPressed = b.accentPressed;
        this.accentMuted = b.accentMuted;
        this.success = b.success;
        this.warning = b.warning;
        this.error = b.error;
        this.info = b.info;
        this.borderDefault = b.borderDefault;
        this.borderSubtle = b.borderSubtle;
        this.borderFocused = b.borderFocused;
        this.editorBg = b.editorBg;
        this.editorGutter = b.editorGutter;
        this.editorLineHighlight = b.editorLineHighlight;
        this.editorSelection = b.editorSelection;
        this.tableBg = b.tableBg;
        this.tableAltRow = b.tableAltRow;
        this.tableHeader = b.tableHeader;
        this.tableSelection = b.tableSelection;
        this.toolbarBg = b.toolbarBg;
        this.statusBarBg = b.statusBarBg;
        this.menuBg = b.menuBg;
        this.menuHover = b.menuHover;
        this.splashBg = b.splashBg;
        this.splashText = b.splashText;
        this.splashGlow = b.splashGlow;
        this.scrollTrack = b.scrollTrack;
        this.scrollThumb = b.scrollThumb;
        this.shadowLight = b.shadowLight;
        this.shadowMedium = b.shadowMedium;
        this.shadowHeavy = b.shadowHeavy;
    }

    // ========== Factory Methods ==========

    public static ColorPalette dark() {
        return new Builder()
            // Backgrounds
            .bgPrimary(new Color(30, 30, 30))
            .bgSecondary(new Color(37, 37, 38))
            .bgTertiary(new Color(45, 45, 48))
            .bgElevated(new Color(50, 50, 54))
            .bgOverlay(new Color(0, 0, 0, 180))
            // Text
            .textPrimary(new Color(230, 230, 230))
            .textSecondary(new Color(180, 180, 180))
            .textMuted(new Color(120, 120, 120))
            .textInverse(new Color(30, 30, 30))
            .textLink(new Color(75, 156, 245))
            // Accent (cool blue)
            .accentPrimary(new Color(55, 148, 255))
            .accentHover(new Color(75, 165, 255))
            .accentPressed(new Color(40, 130, 230))
            .accentMuted(new Color(55, 148, 255, 40))
            // Semantic
            .success(new Color(72, 199, 142))
            .warning(new Color(255, 183, 77))
            .error(new Color(239, 83, 80))
            .info(new Color(66, 165, 245))
            // Borders
            .borderDefault(new Color(60, 60, 64))
            .borderSubtle(new Color(50, 50, 54))
            .borderFocused(new Color(55, 148, 255))
            // Editor
            .editorBg(new Color(28, 28, 30))
            .editorGutter(new Color(35, 35, 38))
            .editorLineHighlight(new Color(40, 40, 44))
            .editorSelection(new Color(55, 148, 255, 60))
            // Table
            .tableBg(new Color(30, 30, 30))
            .tableAltRow(new Color(35, 35, 38))
            .tableHeader(new Color(45, 45, 48))
            .tableSelection(new Color(55, 148, 255, 50))
            // Chrome
            .toolbarBg(new Color(37, 37, 38))
            .statusBarBg(new Color(0, 122, 204))
            .menuBg(new Color(37, 37, 38))
            .menuHover(new Color(50, 50, 54))
            // Splash
            .splashBg(new Color(0, 0, 0))
            .splashText(new Color(255, 255, 255))
            .splashGlow(new Color(50, 150, 255))
            // Scrollbar
            .scrollTrack(new Color(37, 37, 38))
            .scrollThumb(new Color(80, 80, 80))
            // Shadows
            .shadowLight(new Color(0, 0, 0, 30))
            .shadowMedium(new Color(0, 0, 0, 60))
            .shadowHeavy(new Color(0, 0, 0, 100))
            .build();
    }

    public static ColorPalette light() {
        return new Builder()
            // Backgrounds
            .bgPrimary(new Color(255, 255, 255))
            .bgSecondary(new Color(245, 245, 247))
            .bgTertiary(new Color(235, 235, 238))
            .bgElevated(new Color(255, 255, 255))
            .bgOverlay(new Color(0, 0, 0, 100))
            // Text
            .textPrimary(new Color(30, 30, 30))
            .textSecondary(new Color(80, 80, 85))
            .textMuted(new Color(150, 150, 155))
            .textInverse(new Color(255, 255, 255))
            .textLink(new Color(0, 102, 204))
            // Accent (same brand blue)
            .accentPrimary(new Color(0, 122, 204))
            .accentHover(new Color(20, 140, 220))
            .accentPressed(new Color(0, 100, 180))
            .accentMuted(new Color(0, 122, 204, 30))
            // Semantic
            .success(new Color(46, 160, 67))
            .warning(new Color(218, 143, 15))
            .error(new Color(207, 34, 46))
            .info(new Color(9, 105, 218))
            // Borders
            .borderDefault(new Color(215, 215, 220))
            .borderSubtle(new Color(230, 230, 233))
            .borderFocused(new Color(0, 122, 204))
            // Editor
            .editorBg(new Color(255, 255, 255))
            .editorGutter(new Color(245, 245, 247))
            .editorLineHighlight(new Color(245, 245, 250))
            .editorSelection(new Color(0, 122, 204, 40))
            // Table
            .tableBg(new Color(255, 255, 255))
            .tableAltRow(new Color(248, 248, 250))
            .tableHeader(new Color(240, 240, 243))
            .tableSelection(new Color(0, 122, 204, 40))
            // Chrome
            .toolbarBg(new Color(245, 245, 247))
            .statusBarBg(new Color(0, 122, 204))
            .menuBg(new Color(255, 255, 255))
            .menuHover(new Color(235, 235, 238))
            // Splash
            .splashBg(new Color(255, 255, 255))
            .splashText(new Color(30, 30, 30))
            .splashGlow(new Color(0, 122, 204))
            // Scrollbar
            .scrollTrack(new Color(245, 245, 247))
            .scrollThumb(new Color(200, 200, 205))
            // Shadows
            .shadowLight(new Color(0, 0, 0, 8))
            .shadowMedium(new Color(0, 0, 0, 15))
            .shadowHeavy(new Color(0, 0, 0, 30))
            .build();
    }

    // ========== Builder ==========

    public static class Builder {
        private Color bgPrimary, bgSecondary, bgTertiary, bgElevated, bgOverlay;
        private Color textPrimary, textSecondary, textMuted, textInverse, textLink;
        private Color accentPrimary, accentHover, accentPressed, accentMuted;
        private Color success, warning, error, info;
        private Color borderDefault, borderSubtle, borderFocused;
        private Color editorBg, editorGutter, editorLineHighlight, editorSelection;
        private Color tableBg, tableAltRow, tableHeader, tableSelection;
        private Color toolbarBg, statusBarBg, menuBg, menuHover;
        private Color splashBg, splashText, splashGlow;
        private Color scrollTrack, scrollThumb;
        private Color shadowLight, shadowMedium, shadowHeavy;

        public Builder bgPrimary(Color c) { this.bgPrimary = c; return this; }
        public Builder bgSecondary(Color c) { this.bgSecondary = c; return this; }
        public Builder bgTertiary(Color c) { this.bgTertiary = c; return this; }
        public Builder bgElevated(Color c) { this.bgElevated = c; return this; }
        public Builder bgOverlay(Color c) { this.bgOverlay = c; return this; }
        public Builder textPrimary(Color c) { this.textPrimary = c; return this; }
        public Builder textSecondary(Color c) { this.textSecondary = c; return this; }
        public Builder textMuted(Color c) { this.textMuted = c; return this; }
        public Builder textInverse(Color c) { this.textInverse = c; return this; }
        public Builder textLink(Color c) { this.textLink = c; return this; }
        public Builder accentPrimary(Color c) { this.accentPrimary = c; return this; }
        public Builder accentHover(Color c) { this.accentHover = c; return this; }
        public Builder accentPressed(Color c) { this.accentPressed = c; return this; }
        public Builder accentMuted(Color c) { this.accentMuted = c; return this; }
        public Builder success(Color c) { this.success = c; return this; }
        public Builder warning(Color c) { this.warning = c; return this; }
        public Builder error(Color c) { this.error = c; return this; }
        public Builder info(Color c) { this.info = c; return this; }
        public Builder borderDefault(Color c) { this.borderDefault = c; return this; }
        public Builder borderSubtle(Color c) { this.borderSubtle = c; return this; }
        public Builder borderFocused(Color c) { this.borderFocused = c; return this; }
        public Builder editorBg(Color c) { this.editorBg = c; return this; }
        public Builder editorGutter(Color c) { this.editorGutter = c; return this; }
        public Builder editorLineHighlight(Color c) { this.editorLineHighlight = c; return this; }
        public Builder editorSelection(Color c) { this.editorSelection = c; return this; }
        public Builder tableBg(Color c) { this.tableBg = c; return this; }
        public Builder tableAltRow(Color c) { this.tableAltRow = c; return this; }
        public Builder tableHeader(Color c) { this.tableHeader = c; return this; }
        public Builder tableSelection(Color c) { this.tableSelection = c; return this; }
        public Builder toolbarBg(Color c) { this.toolbarBg = c; return this; }
        public Builder statusBarBg(Color c) { this.statusBarBg = c; return this; }
        public Builder menuBg(Color c) { this.menuBg = c; return this; }
        public Builder menuHover(Color c) { this.menuHover = c; return this; }
        public Builder splashBg(Color c) { this.splashBg = c; return this; }
        public Builder splashText(Color c) { this.splashText = c; return this; }
        public Builder splashGlow(Color c) { this.splashGlow = c; return this; }
        public Builder scrollTrack(Color c) { this.scrollTrack = c; return this; }
        public Builder scrollThumb(Color c) { this.scrollThumb = c; return this; }
        public Builder shadowLight(Color c) { this.shadowLight = c; return this; }
        public Builder shadowMedium(Color c) { this.shadowMedium = c; return this; }
        public Builder shadowHeavy(Color c) { this.shadowHeavy = c; return this; }

        public ColorPalette build() { return new ColorPalette(this); }
    }
}
