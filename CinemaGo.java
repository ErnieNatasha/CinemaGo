
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class CinemaGo extends JFrame {

    // CinemaGo Theme Colors
    private final Color DARK_RED = new Color(35, 12, 20);
    private final Color RED = new Color(150, 25, 40);
    private final Color GOLD = new Color(220, 165, 65);
    private final Color WHITE = Color.WHITE;

    public CinemaGo() {

        displayHomePage();
    }

    // =================================
    // DISPLAY HOME PAGE
    // =================================

    private void displayHomePage() {

        setTitle("CinemaGo - Movie Ticket Booking System");
        setSize(650, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(
                new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        mainPanel.setBackground(DARK_RED);

        mainPanel.setBorder(
                new EmptyBorder(20, 30, 25, 30));

        // =================================
        // CINEMAGO LOGO
        // =================================

        ImageIcon logo = new ImageIcon("cinemago-logo.png");

        JLabel logoLabel;

        if (logo.getIconWidth() > 0 &&
                logo.getIconHeight() > 0) {

            double scale = Math.min(
                    430.0 / logo.getIconWidth(),
                    260.0 / logo.getIconHeight());

            int width = (int) (logo.getIconWidth() * scale);

            int height = (int) (logo.getIconHeight() * scale);

            Image scaledImage = logo.getImage()
                    .getScaledInstance(
                            width,
                            height,
                            Image.SCALE_SMOOTH);

            logoLabel = new JLabel(
                    new ImageIcon(scaledImage));

        } else {

            logoLabel = new JLabel("CinemaGo");
            logoLabel.setForeground(GOLD);
            logoLabel.setFont(
                    new Font("Arial", Font.BOLD, 35));
        }

        logoLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        // =================================
        // SUBTITLE
        // =================================

        JLabel subtitle = new JLabel(
                "MOVIE TICKET BOOKING SYSTEM");

        subtitle.setFont(
                new Font("Arial", Font.BOLD, 20));

        subtitle.setForeground(GOLD);

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        // =================================
        // WELCOME MESSAGE
        // =================================

        JLabel welcome = new JLabel(
                "Welcome! Enjoy your favourite movies.");

        welcome.setFont(
                new Font("Arial", Font.PLAIN, 15));

        welcome.setForeground(WHITE);

        welcome.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        // =================================
        // VIEW AVAILABLE MOVIES BUTTON
        // =================================

        JButton viewButton = new JButton(
                "Browse Movies");

        viewButton.setFont(
                new Font("Arial", Font.BOLD, 15));

        viewButton.setBackground(RED);
        viewButton.setForeground(WHITE);

        viewButton.setFocusPainted(false);
        viewButton.setBorderPainted(false);

        viewButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        viewButton.setPreferredSize(
                new Dimension(220, 45));

        viewButton.setMaximumSize(
                new Dimension(220, 45));

        viewButton.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        // Open Movie Display
        viewButton.addActionListener(e -> {

            new MovieDisplay();

        });

        // =================================
        // EXIT BUTTON
        // =================================

        JButton exitButton = new JButton("Exit");

        exitButton.setFont(
                new Font("Arial", Font.BOLD, 15));

        exitButton.setBackground(GOLD);
        exitButton.setForeground(DARK_RED);

        exitButton.setFocusPainted(false);
        exitButton.setBorderPainted(false);

        exitButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        exitButton.setPreferredSize(
                new Dimension(220, 45));

        exitButton.setMaximumSize(
                new Dimension(220, 45));

        exitButton.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        // Exit Application
        exitButton.addActionListener(e -> {

            System.exit(0);

        });

        // =================================
        // ADD COMPONENTS
        // =================================

        mainPanel.add(logoLabel);

        mainPanel.add(Box.createVerticalStrut(20));

        mainPanel.add(subtitle);

        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(welcome);

        mainPanel.add(Box.createVerticalStrut(40));

        mainPanel.add(viewButton);

        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(exitButton);

        mainPanel.add(Box.createVerticalGlue());

        add(mainPanel);

        setVisible(true);
    }

    // =================================
    // MAIN METHOD
    // =================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new CinemaGo();

        });
    }
}
