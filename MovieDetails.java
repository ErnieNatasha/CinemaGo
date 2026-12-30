import javax.swing.*;
import java.awt.*;

public class MovieDetails extends JFrame {
    private final Color DARK_RED = new Color(35, 12, 20);
    private final Color RED = new Color(150, 25, 40);
    private final Color GOLD = new Color(220, 165, 65);
    private final Color WHITE = Color.WHITE;

    // Constructor
    public MovieDetails(Movie movie) {
        setTitle("CinemaGo - Movie Details");
        setSize(550, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(10, 1, 10, 10));
        panel.setBackground(DARK_RED);
        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 30, 20, 30));
        JLabel heading = new JLabel(
                "MOVIE DETAILS", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(GOLD);

        // Movie Information
        JLabel name = new JLabel("Movie: " + movie.getMovieName());
        JLabel genre = new JLabel("Genre: " + movie.getGenre());
        JLabel duration = new JLabel("Duration: " + movie.getDuration());
        JLabel language = new JLabel("Language: " + movie.getLanguage());
        name.setForeground(WHITE);
        genre.setForeground(WHITE);
        duration.setForeground(WHITE);
        language.setForeground(WHITE);

        // Ticket Prices
        JLabel price = new JLabel("TICKET PRICES");
        price.setForeground(GOLD);
        JLabel price1 = new JLabel(String.format(
                "Adult: RM%.2f          Children: RM%.2f",
                movie.getAdultPrice(), movie.getChildrenPrice()));
        JLabel price2 = new JLabel(String.format(
                "Student: RM%.2f       OKU: RM%.2f",
                movie.getStudentPrice(), movie.getOkuPrice()));
        price1.setForeground(WHITE);
        price2.setForeground(WHITE);

        // Next Button
        JButton nextButton = new JButton("Select Date & Showtime");
        nextButton.setBackground(RED);
        nextButton.setForeground(WHITE);
        nextButton.addActionListener(e -> {
            new Showtime(movie, this);
            setVisible(false);
        });

        // Back Button
        JButton backButton = new JButton("Back");
        backButton.setBackground(GOLD);
        backButton.setForeground(DARK_RED);
        backButton.addActionListener(e -> dispose());

        panel.add(heading);
        panel.add(name);
        panel.add(genre);
        panel.add(duration);
        panel.add(language);
        panel.add(price);
        panel.add(price1);
        panel.add(price2);
        panel.add(nextButton);
        panel.add(backButton);
        add(panel);
        setVisible(true);
    }
}