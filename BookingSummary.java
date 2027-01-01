import javax.swing.*;
import java.awt.*;

public class BookingSummary extends JFrame {

        private final Color DARK_RED = new Color(35, 12, 20);
        private final Color RED = new Color(150, 25, 40);
        private final Color GOLD = new Color(220, 165, 65);
        private final Color WHITE = Color.WHITE;

        // Constructor
        public BookingSummary(Booking booking, SeatSelection previous) {

                setTitle("CinemaGo - Booking Summary");
                setSize(550, 650);
                setLocationRelativeTo(null);
                setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                // Main Panel
                JPanel mainPanel = new JPanel();
                mainPanel.setLayout(new BorderLayout(15, 15));
                mainPanel.setBackground(DARK_RED);
                mainPanel.setBorder(
                                BorderFactory.createEmptyBorder(25, 30, 25, 30));

                // Heading
                JLabel heading = new JLabel(
                                "BOOKING SUMMARY", JLabel.CENTER);
                heading.setFont(new Font("Arial", Font.BOLD, 25));
                heading.setForeground(GOLD);

                // Booking Information Panel
                JPanel detailsPanel = new JPanel();
                detailsPanel.setLayout(new GridLayout(0, 1, 10, 10));
                detailsPanel.setBackground(DARK_RED);

                JLabel movieLabel = new JLabel(
                                "Movie: " + booking.getMovie().getMovieName());

                JLabel dateLabel = new JLabel(
                                "Booking Date: " + booking.getBookingDate());

                JLabel timeLabel = new JLabel(
                                "Showtime: " + booking.getShowtime());

                JLabel seatsLabel = new JLabel(
                                "Selected Seats: " + booking.getSelectedSeats());

                JLabel adultLabel = new JLabel(
                                "Adult Tickets: " + booking.getAdultQuantity());

                JLabel childrenLabel = new JLabel(
                                "Children Tickets: " + booking.getChildrenQuantity());

                JLabel studentLabel = new JLabel(
                                "Student Tickets: " + booking.getStudentQuantity());

                JLabel okuLabel = new JLabel(
                                "OKU Tickets: " + booking.getOkuQuantity());

                JLabel quantityLabel = new JLabel(
                                "Total Tickets: " + booking.getTotalTickets());

                JLabel priceLabel = new JLabel(
                                String.format("Total Amount: RM%.2f",
                                                booking.getTotalAmount()));

                // Style Labels
                JLabel[] labels = {
                                movieLabel, dateLabel, timeLabel, seatsLabel,
                                adultLabel, childrenLabel, studentLabel,
                                okuLabel, quantityLabel, priceLabel
                };

                for (JLabel label : labels) {
                        label.setForeground(WHITE);
                        label.setFont(new Font("Arial", Font.PLAIN, 15));
                        detailsPanel.add(label);
                }

                // Highlight Total Amount
                priceLabel.setForeground(GOLD);
                priceLabel.setFont(
                                new Font("Arial", Font.BOLD, 20));

                // Button Panel
                JPanel buttonPanel = new JPanel(
                                new GridLayout(1, 2, 15, 10));
                buttonPanel.setBackground(DARK_RED);

                JButton backButton = new JButton("Back");
                backButton.setBackground(GOLD);
                backButton.setForeground(DARK_RED);

                JButton continueButton = new JButton("Continue");
                continueButton.setBackground(RED);
                continueButton.setForeground(WHITE);

                // Back Button
                backButton.addActionListener(e -> {
                        // Reopen the same seat map with its selected seats and quantities.
                        previous.setVisible(true);
                        dispose();
                });

                // Continue Button
                continueButton.addActionListener(e -> {
                        new CustomerDetails(booking, this);
                        dispose();
                });

                buttonPanel.add(backButton);
                buttonPanel.add(continueButton);

                // Add Components
                mainPanel.add(heading, BorderLayout.NORTH);
                mainPanel.add(detailsPanel, BorderLayout.CENTER);
                mainPanel.add(buttonPanel, BorderLayout.SOUTH);

                add(mainPanel);
                setVisible(true);
        }
}
