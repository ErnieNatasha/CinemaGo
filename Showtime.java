import javax.swing.*;
import java.awt.*;
import java.time.*;

public class Showtime extends JFrame {
    private final Color DARK_RED = new Color(35, 12, 20);
    private final Color RED = new Color(150, 25, 40);
    private final Color GOLD = new Color(220, 165, 65);

    // Constructor
    public Showtime(Movie movie, MovieDetails previous) {
        setTitle("CinemaGo - Date & Showtime");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Main Panel
        JPanel panel = new JPanel(new GridLayout(8, 1, 10, 10));
        panel.setBackground(DARK_RED);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        JLabel heading = new JLabel("DATE & SHOWTIME", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(GOLD);
        JLabel name = new JLabel("Movie: " + movie.getMovieName());
        name.setForeground(Color.WHITE);

        // Date Selection
        JLabel dateLabel = new JLabel("Select Date:");
        dateLabel.setForeground(Color.WHITE);
        JComboBox<LocalDate> dateBox = new JComboBox<>();

        // Generate 7 dates automatically
        for (int i = 0; i < 7; i++) {
            dateBox.addItem(LocalDate.now().plusDays(i));
        }

        // Showtime Selection
        JLabel timeLabel = new JLabel("Select Showtime:");
        timeLabel.setForeground(Color.WHITE);
        JComboBox<LocalTime> timeBox = new JComboBox<>();

        // Update available showtimes
        dateBox.addActionListener(e -> {
            LocalDate date = (LocalDate) dateBox.getSelectedItem();
            timeBox.removeAllItems();
            for (int hour = 11; hour <= 23; hour += 3) {
                if (date.atTime(hour, 0).isAfter(LocalDateTime.now())) {
                    timeBox.addItem(LocalTime.of(hour, 0));
                }
            }
        });

        // Load today's showtimes
        dateBox.setSelectedIndex(0);

        // Next Button
        JButton nextButton = new JButton("Select Seats");
        nextButton.setBackground(RED);
        nextButton.setForeground(Color.WHITE);
        nextButton.addActionListener(e -> {
            LocalDate date = (LocalDate) dateBox.getSelectedItem();
            LocalTime time = (LocalTime) timeBox.getSelectedItem();

            if (time == null ||
                    !date.atTime(time).isAfter(LocalDateTime.now())) {
                JOptionPane.showMessageDialog(
                        this, "Please choose an available showtime!");
                dateBox.setSelectedIndex(dateBox.getSelectedIndex());
            } else {
                new SeatSelection(movie, date.toString(),
                        time.toString(), this);
                setVisible(false);
            }
        });

        // Back Button
        JButton backButton = new JButton("Back");
        backButton.setBackground(GOLD);
        backButton.addActionListener(e -> {
            previous.setVisible(true);
            dispose();
        });

        panel.add(heading);
        panel.add(name);
        panel.add(dateLabel);
        panel.add(dateBox);
        panel.add(timeLabel);
        panel.add(timeBox);
        panel.add(nextButton);
        panel.add(backButton);
        add(panel);
        setVisible(true);
    }
}