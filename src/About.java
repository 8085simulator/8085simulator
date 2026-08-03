import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class About extends JFrame {

    public About() {
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("About " + Branding.APP_NAME);
        setAlwaysOnTop(true);
        setResizable(false);
        setSize(400, 250);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Logo
        JLabel logoLabel = new JLabel();
        Image img = ResourceLoader.loadImage(Branding.LOGO_PATH);
        if (img != null) {
            logoLabel.setIcon(new ImageIcon(img.getScaledInstance(80, 80, Image.SCALE_SMOOTH)));
            setIconImage(img);
        }
        logoLabel.setVerticalAlignment(SwingConstants.TOP);
        mainPanel.add(logoLabel, BorderLayout.WEST);

        // Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(Branding.FULL_TITLE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        
        JLabel taglineLabel = new JLabel(Branding.TAGLINE);
        taglineLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        taglineLabel.setForeground(Color.LIGHT_GRAY);

        JLabel versionLabel = new JLabel("Version: " + Branding.VERSION);
        versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        JLabel linkLabel = new JLabel("<html><a href=\"\">" + Branding.WEBSITE + "</a></html>");
        linkLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        linkLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    Desktop.getDesktop().browse(new URI(Branding.WEBSITE));
                } catch (Exception ex) {}
            }
        });

        infoPanel.add(titleLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        infoPanel.add(taglineLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        infoPanel.add(versionLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        infoPanel.add(linkLabel);

        mainPanel.add(infoPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener((ActionEvent e) -> dispose());
        btnPanel.add(closeBtn);

        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new About().setVisible(true));
    }
}