import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SeatSelection extends JFrame {

        private final Color DARK_RED = new Color(35, 12, 20);
        private final Color RED = new Color(150, 25, 40);
        private final Color GOLD = new Color(220, 165, 65);
        private final Color WHITE = Color.WHITE;

        // Store Selected Seats
        private ArrayList<String> selectedSeats = new ArrayList<>();

        // Constructor
        public SeatSelection(Movie movie, String date,
                        String time, Showtime previous) {
                setTitle("CinemaGo - Seat Selection");
                setSize(650, 700);
                setLocationRelativeTo(null);
                setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                // Main Panel
                JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
                mainPanel.setBackground(DARK_RED);
                mainPanel.setBorder(
                                BorderFactory.createEmptyBorder(20, 25, 20, 25));
                JPanel header = new JPanel(new GridLayout(3, 1, 5, 10));
                header.setBackground(DARK_RED);
                JLabel heading = new JLabel(
                                "SELECT YOUR SEATS", JLabel.CENTER);
                heading.setFont(new Font("Arial", Font.BOLD, 24));
                heading.setForeground(GOLD);
                JLabel info = new JLabel(
                                movie.getMovieName() + " | " + date + " | " + time,
                                JLabel.CENTER);
                info.setForeground(WHITE);
                JLabel screen = new JLabel(
                                "S C R E E N", JLabel.CENTER);

                screen.setOpaque(true);
                screen.setBackground(GOLD);
                screen.setForeground(DARK_RED);
                header.add(heading);
                header.add(info);
                header.add(screen);

                // Seat Panel
                JPanel seatPanel = new JPanel(new GridLayout(5, 8, 8, 8));
                seatPanel.setBackground(DARK_RED);
                JLabel seatLabel = new JLabel("Selected Seats: None");
                seatLabel.setForeground(WHITE);

                // Generate 40 Seats
                for (char row = 'A'; row <= 'E'; row++) {
                        for (int col = 1; col <= 8; col++) {
                                String seatNumber = "" + row + col;
                                JButton seat = new JButton(seatNumber);
                                seat.setBackground(WHITE);
                                seat.setForeground(DARK_RED);

                                // Select and Deselect Seats
                                seat.addActionListener(e -> {
                                        if (selectedSeats.contains(seatNumber)) {
                                                selectedSeats.remove(seatNumber);
                                                seat.setBackground(WHITE);
                                        } else {
                                                selectedSeats.add(seatNumber);
                                                seat.setBackground(GOLD);
                                        }
                                        seatLabel.setText(
                                                        "Selected Seats: " + selectedSeats);
                                });
                                seatPanel.add(seat);
                        }
                }

                // Ticket Category Panel
                JPanel ticketPanel = new JPanel(new GridLayout(4, 2, 10, 5));
                ticketPanel.setBackground(DARK_RED);
                JLabel ticketHeading = new JLabel("TICKET CATEGORY");
                ticketHeading.setFont(new Font("Arial", Font.BOLD, 16));
                ticketHeading.setForeground(GOLD);

                // Ticket Prices
                JLabel adultLabel = new JLabel(
                                String.format("Adult - RM%.2f", movie.getAdultPrice()));
                JLabel childrenLabel = new JLabel(
                                String.format("Children - RM%.2f", movie.getChildrenPrice()));
                JLabel studentLabel = new JLabel(
                                String.format("Student - RM%.2f", movie.getStudentPrice()));
                JLabel okuLabel = new JLabel(
                                String.format("OKU - RM%.2f", movie.getOkuPrice()));

                adultLabel.setForeground(WHITE);
                childrenLabel.setForeground(WHITE);
                studentLabel.setForeground(WHITE);
                okuLabel.setForeground(WHITE);

                // Ticket Quantity
                JComboBox<Integer> adultBox = new JComboBox<>();
                JComboBox<Integer> childrenBox = new JComboBox<>();
                JComboBox<Integer> studentBox = new JComboBox<>();
                JComboBox<Integer> okuBox = new JComboBox<>();

                for (int i = 0; i <= 40; i++) {
                        adultBox.addItem(i);
                        childrenBox.addItem(i);
                        studentBox.addItem(i);
                        okuBox.addItem(i);
                }

                ticketPanel.add(adultLabel);
                ticketPanel.add(adultBox);
                ticketPanel.add(childrenLabel);
                ticketPanel.add(childrenBox);
                ticketPanel.add(studentLabel);
                ticketPanel.add(studentBox);
                ticketPanel.add(okuLabel);
                ticketPanel.add(okuBox);

                // Bottom Panel
                JPanel bottomPanel = new JPanel();
                bottomPanel.setLayout(
                                new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
                bottomPanel.setBackground(DARK_RED);

                // Continue Button
                JButton continueButton = new JButton("Continue");
                continueButton.setBackground(RED);
                continueButton.setForeground(WHITE);
                continueButton.setMaximumSize(
                                new Dimension(Integer.MAX_VALUE, 35));
                continueButton.addActionListener(e -> {
                        try {
                                checkSeats();
                                int adult = (Integer) adultBox.getSelectedItem();
                                int children = (Integer) childrenBox.getSelectedItem();
                                int student = (Integer) studentBox.getSelectedItem();
                                int oku = (Integer) okuBox.getSelectedItem();
                                int totalTickets = adult + children + student + oku;

                                // Check Ticket Quantity
                                if (totalTickets != selectedSeats.size()) {
                                        throw new IllegalStateException(
                                                        "Total tickets must match the number of selected seats!");
                                }

                                // Create Booking Object
                                Booking booking = new Booking(
                                                movie,
                                                date,
                                                time,
                                                selectedSeats,
                                                adult,
                                                children,
                                                student,
                                                oku);

                                // Open Booking Summary
                                new BookingSummary(booking, this);

                                // Close Seat Selection
                                dispose();

                        } catch (IllegalStateException ex) {
                                JOptionPane.showMessageDialog(
                                                this,
                                                ex.getMessage(),
                                                "Warning",
                                                JOptionPane.WARNING_MESSAGE);
                        }
                });

                // Back Button
                JButton backButton = new JButton("Back");
                backButton.setBackground(GOLD);
                backButton.setForeground(DARK_RED);
                backButton.setMaximumSize(
                                new Dimension(Integer.MAX_VALUE, 35));
                backButton.addActionListener(e -> {
                        previous.setVisible(true);
                        dispose();
                });

                seatLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                ticketHeading.setAlignmentX(Component.LEFT_ALIGNMENT);
                ticketPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
                continueButton.setAlignmentX(Component.LEFT_ALIGNMENT);
                backButton.setAlignmentX(Component.LEFT_ALIGNMENT);
                bottomPanel.add(seatLabel);
                bottomPanel.add(Box.createVerticalStrut(10));
                bottomPanel.add(ticketHeading);
                bottomPanel.add(Box.createVerticalStrut(10));
                bottomPanel.add(ticketPanel);
                bottomPanel.add(Box.createVerticalStrut(15));
                bottomPanel.add(continueButton);
                bottomPanel.add(Box.createVerticalStrut(5));
                bottomPanel.add(backButton);
                mainPanel.add(header, BorderLayout.NORTH);
                mainPanel.add(seatPanel, BorderLayout.CENTER);
                mainPanel.add(bottomPanel, BorderLayout.SOUTH);
                add(mainPanel);
                setVisible(true);
        }

        private void checkSeats() {
                if (selectedSeats.isEmpty()) {
                        throw new IllegalStateException(
                                        "Please select at least one seat!");
                }
        }
}