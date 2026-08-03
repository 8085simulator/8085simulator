import javax.swing.SwingUtilities;

public class Launcher {

    private static Assembler mainApp;

    public static void main(String[] args) {
        // Initialize the theme engine (replaces manual FlatLaf setup)
        ThemeManager.init(ThemeManager.Theme.DARK);
        
        Thread backgroundLoader = new Thread(() -> {
            try {
                Class.forName("Assembler");
                Class.forName("Matrix");
                Class.forName("AssemblerEngine");
                Class.forName("TextEditor");
                mainApp = new Assembler();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        backgroundLoader.setPriority(Thread.MIN_PRIORITY);
        backgroundLoader.start();

        SwingUtilities.invokeLater(() -> {
            SplashScreen splash = new SplashScreen(() -> {
                SwingUtilities.invokeLater(() -> {
                    if (mainApp != null) {
                        mainApp.setVisible(true);
                    } else {
                        Assembler.main(args);
                    }
                });
            });
            splash.startAnimation();
        });
    }
}
