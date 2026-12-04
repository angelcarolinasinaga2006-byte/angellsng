import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class BirthdayAnimation extends JPanel implements ActionListener {

    Timer timer;
    Random random = new Random();

    int frame = 0;
    boolean showMessage = false;

    int[] confettiX = new int[100];
    int[] confettiY = new int[100];
    int[] confettiSpeed = new int[100];

    int[] balloonX = {100, 230, 370, 520, 680, 820};
    int[] balloonY = {700, 600, 750, 650, 800, 720};

    Color[] candyColors = {
        new Color(255, 105, 180),
        new Color(255, 180, 80),
        new Color(130, 200, 255),
        new Color(180, 130, 255),
        new Color(255, 230, 100),
        new Color(100, 230, 190)
    };

    public BirthdayAnimation() {
        setPreferredSize(new Dimension(900, 700));

        for (int i = 0; i < confettiX.length; i++) {
            confettiX[i] = random.nextInt(900);
            confettiY[i] = random.nextInt(700);
            confettiSpeed[i] = 2 + random.nextInt(5);
        }

        timer = new Timer(30, this);
        timer.start();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                if (!showMessage) {
                    if (e.getX() >= 300 && e.getX() <= 600
                            && e.getY() >= 480 && e.getY() <= 560) {
                        showMessage = true;
                    }
                } else {
                    if (e.getX() >= 350 && e.getX() <= 550
                            && e.getY() >= 570 && e.getY() <= 630) {
                        showMessage = false;
                    }
                }
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        frame++;

        // Confetti bergerak
        for (int i = 0; i < confettiY.length; i++) {
            confettiY[i] += confettiSpeed[i];

            if (confettiY[i] > 700) {
                confettiY[i] = -10;
                confettiX[i] = random.nextInt(900);
            }
        }

        // Balon bergerak naik
        for (int i = 0; i < balloonY.length; i++) {
            balloonY[i] -= 1 + (i % 3);

            if (balloonY[i] < -150) {
                balloonY[i] = 750 + random.nextInt(200);
                balloonX[i] = 50 + random.nextInt(800);
            }
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        drawBackground(g2);
        drawClouds(g2);
        drawBalloons(g2);
        drawConfetti(g2);

        if (!showMessage) {
            drawOpening(g2);
        } else {
            drawBirthdayMessage(g2);
        }
    }

    // ================= BACKGROUND =================

    private void drawBackground(Graphics2D g2) {

        GradientPaint gradient = new GradientPaint(
            0, 0,
            new Color(255, 220, 240),
            900, 700,
            new Color(255, 240, 190)
        );

        g2.setPaint(gradient);
        g2.fillRect(0, 0, 900, 700);

        // Lingkaran dekorasi
        for (int i = 0; i < 15; i++) {
            int x = (i * 73) % 900;
            int y = (i * 97) % 700;

            g2.setColor(new Color(255, 255, 255, 60));
            g2.fillOval(x, y, 70, 70);
        }
    }

    // ================= CLOUDS =================

    private void drawClouds(Graphics2D g2) {

        g2.setColor(new Color(255, 255, 255, 180));

        drawCloud(g2, 60, 80);
        drawCloud(g2, 650, 100);
        drawCloud(g2, 300, 40);
        drawCloud(g2, 740, 350);
    }

    private void drawCloud(Graphics2D g2, int x, int y) {

        g2.fillOval(x, y, 90, 50);
        g2.fillOval(x + 30, y - 20, 70, 60);
        g2.fillOval(x + 60, y, 90, 50);
        g2.fillOval(x + 20, y + 10, 100, 40);
    }

    // ================= BALLOONS =================

    private void drawBalloons(Graphics2D g2) {

        for (int i = 0; i < balloonX.length; i++) {

            int x = balloonX[i];
            int y = balloonY[i];

            Color color = candyColors[i % candyColors.length];

            // Tali balon
            g2.setColor(new Color(150, 120, 150));
            g2.drawLine(x, y + 55, x + 10, y + 120);

            // Balon
            g2.setColor(color);
            g2.fillOval(x, y, 60, 75);

            // Kilauan balon
            g2.setColor(new Color(255, 255, 255, 180));
            g2.fillOval(x + 12, y + 12, 12, 20);

            // Ikatan
            g2.setColor(color.darker());
            int[] px = {x + 25, x + 35, x + 30};
            int[] py = {y + 70, y + 70, y + 80};

            g2.fillPolygon(px, py, 3);
        }
    }

    // ================= CONFETTI =================

    private void drawConfetti(Graphics2D g2) {

        for (int i = 0; i < confettiX.length; i++) {

            g2.setColor(candyColors[i % candyColors.length]);

            int size = 5 + (i % 6);

            if (i % 2 == 0) {
                g2.fillOval(confettiX[i], confettiY[i], size, size);
            } else {
                g2.fillRect(confettiX[i], confettiY[i], size, size + 4);
            }
        }
    }

    // ================= OPENING SCREEN =================

    private void drawOpening(Graphics2D g2) {

        drawCentered(g2, "SWEET MOMENTS",
                200, new Font("Serif", Font.BOLD, 28),
                new Color(220, 80, 140));

        drawCentered(g2, "HAPPY BIRTHDAY!",
                300, new Font("Serif", Font.BOLD, 65),
                new Color(255, 90, 150));

        drawCentered(g2, "Today is a day full of happiness and magic",
                370, new Font("SansSerif", Font.PLAIN, 23),
                new Color(130, 70, 120));

        drawCentered(g2, "Let's make this moment unforgettable",
                410, new Font("SansSerif", Font.PLAIN, 19),
                new Color(150, 80, 120));

        drawButton(g2, 300, 480, 300, 80,
                "OPEN YOUR SURPRISE");

        drawCentered(g2, "A little happiness made just for you",
                610, new Font("Serif", Font.ITALIC, 18),
                new Color(170, 90, 140));
    }

    // ================= BIRTHDAY MESSAGE =================

    private void drawBirthdayMessage(Graphics2D g2) {

        // Kartu utama
        g2.setColor(new Color(255, 255, 255, 220));
        g2.fillRoundRect(100, 80, 700, 500, 45, 45);

        g2.setColor(new Color(255, 150, 200));
        g2.setStroke(new BasicStroke(4));
        g2.drawRoundRect(100, 80, 700, 500, 45, 45);

        drawCentered(g2, "A SPECIAL DAY FOR YOU",
                145, new Font("Serif", Font.BOLD, 25),
                new Color(220, 80, 140));

        drawCentered(g2, "HAPPY BIRTHDAY!",
                220, new Font("Serif", Font.BOLD, 48),
                new Color(255, 100, 160));

        drawCentered(g2, "May your days be filled with laughter,",
                290, new Font("SansSerif", Font.PLAIN, 21),
                new Color(130, 80, 140));

        drawCentered(g2, "beautiful memories, and endless happiness.",
                325, new Font("SansSerif", Font.PLAIN, 21),
                new Color(130, 80, 140));

        drawCentered(g2, "May every dream you have come closer,",
                385, new Font("SansSerif", Font.PLAIN, 20),
                new Color(150, 80, 130));

        drawCentered(g2, "and may every new chapter bring something wonderful.",
                420, new Font("SansSerif", Font.PLAIN, 19),
                new Color(150, 80, 130));

        drawCentered(g2, "Thank you for sharing your knowledge and inspiration.",
                470, new Font("SansSerif", Font.PLAIN, 17),
                new Color(170, 90, 130));

        drawCentered(g2, "Warmest wishes,",
                510, new Font("Serif", Font.ITALIC, 20),
                new Color(200, 90, 150));

        drawCentered(g2, "Dea Simamora",
                540, new Font("Serif", Font.BOLD, 23),
                new Color(220, 70, 140));

        drawButton(g2, 350, 585, 200, 50, "BACK");
    }

    // ================= BUTTON =================

    private void drawButton(Graphics2D g2,
            int x, int y, int width, int height, String text) {

        GradientPaint buttonGradient = new GradientPaint(
            x, y,
            new Color(255, 120, 190),
            x + width, y + height,
            new Color(255, 170, 120)
        );

        g2.setPaint(buttonGradient);
        g2.fillRoundRect(x, y, width, height, 40, 40);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 20));

        FontMetrics fm = g2.getFontMetrics();

        int textX = x + (width - fm.stringWidth(text)) / 2;
        int textY = y + (height + fm.getAscent() - fm.getDescent()) / 2;

        g2.drawString(text, textX, textY);
    }

    // ================= CENTER TEXT =================

    private void drawCentered(Graphics2D g2,
            String text, int y, Font font, Color color) {

        g2.setFont(font);
        g2.setColor(color);

        FontMetrics fm = g2.getFontMetrics();

        int x = (900 - fm.stringWidth(text)) / 2;

        g2.drawString(text, x, y);
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Candy Pop Birthday");
            BirthdayAnimation animation = new BirthdayAnimation();

            frame.add(animation);
            frame.pack();

            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.setVisible(true);
        });
    }
}