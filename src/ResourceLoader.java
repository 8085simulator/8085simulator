import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

public class ResourceLoader {
    public static Image loadImage(String path) {
        try {
            URL imgUrl = ResourceLoader.class.getResource(path);
            if (imgUrl != null) {
                return new ImageIcon(imgUrl).getImage();
            } else {
                System.err.println("Resource not found: " + path);
                return null;
            }
        } catch (Exception e) {
            System.err.println("Error loading image " + path + ": " + e.getMessage());
            return null;
        }
    }
}
