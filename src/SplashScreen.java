import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class SplashScreen extends JWindow {

    private final Runnable onComplete;
    private Timer timer;
    private long startTime;
    private Image logoImage;

    public SplashScreen(Runnable onComplete) {
        this.onComplete = onComplete;
        
        logoImage = ThemeManager.icons().appLogoNative();
        if (logoImage != null) {
            setIconImage(logoImage);
        }

        initUI();
    }

    private void initUI() {
        AnimationManager anim = ThemeManager.animation();
        int width = 300;
        int height = 250;
        
        setSize(width, height);
        setLocationRelativeTo(null);
        setAlwaysOnTop(true);
        setBackground(new Color(0, 0, 0, 0)); // Transparent window background

        setShape(new RoundRectangle2D.Double(0, 0, width, height,
                anim.CORNER_RADIUS_XLARGE, anim.CORNER_RADIUS_XLARGE));

        SplashPanel panel = new SplashPanel();
        setContentPane(panel);
    }

    public void startAnimation() {
        setVisible(true);
        setOpacity(0f);
        
        startTime = System.currentTimeMillis();
        timer = new Timer(ThemeManager.animation().FRAME_DELAY_MS, e -> updateAnimation());
        timer.start();
    }

    private void updateAnimation() {
        AnimationManager anim = ThemeManager.animation();
        long elapsed = System.currentTimeMillis() - startTime;
        
        if (elapsed >= anim.SPLASH_DURATION) {
            timer.stop();
            setOpacity(0f);
            dispose();
            if (onComplete != null) {
                onComplete.run();
            }
        } else {
            if (elapsed > anim.SPLASH_FADEOUT_START) {
                float progress = (anim.SPLASH_DURATION - elapsed) / 200f;
                setOpacity(anim.easeInOut(progress));
            } else {
                setOpacity(1f);
            }
            repaint();
        }
    }

    private class SplashPanel extends JPanel {
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();
            
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

            int w = getWidth();
            int h = getHeight();

            long elapsed = System.currentTimeMillis() - startTime;
            drawContent(g2d, elapsed, w, h);

            g2d.dispose();
        }

        private void drawContent(Graphics2D g2d, long elapsed, int w, int h) {
            AnimationManager anim = ThemeManager.animation();
            ColorPalette colors = ThemeManager.colors();

            int cx = w / 2;
            int cy = h / 2 - 25;
            int baseLogoSize = IconManager.SIZE_SPLASH;

            // --- PHASE 1: Logo fades in and scales ---
            float logoScale = anim.SPLASH_SCALE_END;
            float logoAlpha = 1f;
            
            if (elapsed <= anim.SPLASH_PHASE1_END) {
                float progress = elapsed / (float) anim.SPLASH_PHASE1_END;
                float eased = anim.easeInOut(progress);
                logoScale = anim.lerp(anim.SPLASH_SCALE_START, anim.SPLASH_SCALE_END, eased);
                logoAlpha = eased;
            }
            
            // --- PHASE 3: Expanding faint circular aura ---
            if (elapsed >= anim.SPLASH_PHASE3_START && elapsed <= anim.SPLASH_PHASE3_END) {
                float progress = (elapsed - anim.SPLASH_PHASE3_START)
                        / (float)(anim.SPLASH_PHASE3_END - anim.SPLASH_PHASE3_START);
                float easedProgress = anim.easeOut(progress);
                
                int auraSize = (int)(baseLogoSize * (1.0f + 1.2f * easedProgress));
                float auraAlpha = 1.0f - easedProgress;
                
                Color glow = colors.splashGlow;
                g2d.setColor(new Color(glow.getRed(), glow.getGreen(), glow.getBlue(),
                        (int)(40 * auraAlpha)));
                g2d.setStroke(new BasicStroke(anim.BORDER_THICK,
                        BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2d.drawOval(cx - auraSize/2, cy - auraSize/2, auraSize, auraSize);
            }

            // --- DRAW LOGO ---
            if (logoImage != null && logoAlpha > 0) {
                anim.setAlpha(g2d, logoAlpha);
                int currSize = (int)(baseLogoSize * logoScale);
                g2d.drawImage(logoImage, cx - currSize/2, cy - currSize/2,
                        currSize, currSize, null);
                anim.setAlpha(g2d, 1f);
            }

            // --- PHASE 2: Text fades upward ---
            float textAlpha = 0f;
            float textYOffset = 10f;
            
            if (elapsed >= anim.SPLASH_PHASE2_START) {
                float progress = Math.min(
                    (elapsed - anim.SPLASH_PHASE2_START) / (float) anim.SPLASH_PHASE2_DURATION, 1f);
                float eased = anim.easeInOut(progress);
                textAlpha = eased;
                textYOffset = 10f * (1f - eased);
            }

            if (textAlpha > 0) {
                anim.setAlpha(g2d, textAlpha);
                
                g2d.setFont(ThemeManager.fonts().displayMedium);
                FontMetrics fm = g2d.getFontMetrics();
                String title = Branding.STUDIO_NAME.toUpperCase();
                
                int textX = cx - fm.stringWidth(title) / 2;
                int textY = cy + 90 + (int) textYOffset;
                
                // Drop shadow for readability
                g2d.setColor(new Color(0, 0, 0, (int)(100 * textAlpha)));
                g2d.drawString(title, textX + 2, textY + 2);
                
                // Main text
                g2d.setColor(colors.splashText);
                g2d.drawString(title, textX, textY);
                
                anim.setAlpha(g2d, 1f);
            }
        }
    }
}
