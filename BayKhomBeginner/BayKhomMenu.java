import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.net.URL;

public class BayKhomMenu {

    static boolean musicOn = true;
    static boolean soundOn = true;

    static Image loadBackgroundImage() {
        String[] paths = {
            "assets/menu_bg.jpg",
            "BayKhomBeginner/assets/menu_bg.jpg",
            "menu_bg.jpg"
        };
        for (String p : paths) {
            File f = new File(p);
            if (f.exists() && f.isFile()) {
                return new ImageIcon(f.getAbsolutePath()).getImage();
            }
        }
        
        URL res = BayKhomMenu.class.getResource("/assets/menu_bg.jpg");
        if (res != null) {
            return new ImageIcon(res).getImage();
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Bay Khom");
            frame.setSize(1050, 700);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);

            final Image bg = loadBackgroundImage();

            // Background panel
            JPanel panel = new JPanel(null) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                    // Draw background image or fallback warm gradient
                    if (bg != null) {
                        g2.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
                        // Subtle dark tint so gold title and buttons stay crisp
                        g2.setColor(new Color(0, 0, 0, 75));
                        g2.fillRect(0, 0, getWidth(), getHeight());
                    } else {
                        GradientPaint gp = new GradientPaint(0, 0, new Color(110, 62, 24),
                                0, getHeight(), new Color(48, 24, 10));
                        g2.setPaint(gp);
                        g2.fillRect(0, 0, getWidth(), getHeight());
                    }

                    // Title with dark drop shadow and gold text
                    g2.setFont(new Font("Serif", Font.BOLD, 64));
                    FontMetrics fm = g2.getFontMetrics();
                    String title = "BAY KHOM";
                    int titleX = (getWidth() - fm.stringWidth(title)) / 2;
                    int titleY = 195;

                    g2.setColor(new Color(45, 20, 5, 220));
                    g2.drawString(title, titleX + 4, titleY + 4);

                    g2.setColor(new Color(255, 215, 100));
                    g2.drawString(title, titleX, titleY);
                }
            };

            // Main menu buttons (wood & gold style)
            panel.add(createWoodButton("New Game", 365, 290, 320, 62, true, frame));
            panel.add(createWoodButton("Rules", 390, 375, 270, 52, false, frame));
            panel.add(createWoodButton("Leaderboard", 390, 440, 270, 52, false, frame));
            panel.add(createWoodButton("Exit", 390, 505, 270, 52, false, frame));

            // Top-right music & sound toggle buttons
            JButton musicBtn = createWoodButton("♪", 935, 22, 50, 50, false, frame);
            JButton soundBtn = createWoodButton("🔊", 990, 22, 50, 50, false, frame);

            for (ActionListener al : musicBtn.getActionListeners()) {
                musicBtn.removeActionListener(al);
            }
            musicBtn.addActionListener(e -> {
                musicOn = !musicOn;
                musicBtn.setText(musicOn ? "♪" : "✕");
            });

            for (ActionListener al : soundBtn.getActionListeners()) {
                soundBtn.removeActionListener(al);
            }
            soundBtn.addActionListener(e -> {
                soundOn = !soundOn;
                soundBtn.setText(soundOn ? "🔊" : "🔇");
            });

            panel.add(musicBtn);
            panel.add(soundBtn);

            frame.setContentPane(panel);
            frame.setVisible(true);
        });
    }

    static JButton createWoodButton(String text, int x, int y, int w, int h, boolean primary, JFrame frame) {
        JButton btn = new JButton(text) {
            boolean hovered = false;

            {
                setBounds(x, y, w, h);
                setContentAreaFilled(false);
                setBorderPainted(false);
                setFocusPainted(false);
                setCursor(new Cursor(Cursor.HAND_CURSOR));
                setForeground(new Color(255, 235, 175));
                setFont(new Font("Serif", Font.BOLD, primary ? 26 : 21));

                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        hovered = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        hovered = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color topColor = primary
                        ? (hovered ? new Color(185, 115, 45) : new Color(155, 90, 32))
                        : (hovered ? new Color(130, 75, 30) : new Color(102, 56, 20));
                Color bottomColor = primary
                        ? new Color(95, 50, 15)
                        : new Color(64, 32, 10);

                RoundRectangle2D shape = new RoundRectangle2D.Float(2, 2, getWidth() - 4, getHeight() - 4, 22, 22);
                g2.setPaint(new GradientPaint(0, 0, topColor, 0, getHeight(), bottomColor));
                g2.fill(shape);

                g2.setStroke(new BasicStroke(primary ? 3f : 2f));
                g2.setColor(hovered ? new Color(255, 230, 130) : new Color(218, 175, 75));
                g2.draw(shape);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        btn.addActionListener(e -> {
            if ("Exit".equals(text)) {
                System.exit(0);
            }
            JOptionPane.showMessageDialog(frame, text + " clicked!");
        });

        return btn;
    }
}
