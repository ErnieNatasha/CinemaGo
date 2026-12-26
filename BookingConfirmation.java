import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class BookingConfirmation extends JFrame {
    private final Color DARK_RED = new Color(35, 12, 20);
    private final Color RED = new Color(150, 25, 40);
    private final Color GOLD = new Color(220, 165, 65);
    private final Payment payment;
    private final String ticket;

    public BookingConfirmation(Payment payment) {
        if (payment.getBookingId() == null) {
            throw new IllegalStateException("Confirm the payment first.");
        }
        this.payment = payment;
        ticket = buildTicket(payment);
        setTitle("CinemaGo - Booking Confirmation");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(0, 18));
        main.setBackground(DARK_RED);
        main.setBorder(BorderFactory.createEmptyBorder(26, 32, 26, 32));
        JLabel heading = new JLabel("BOOKING CONFIRMED", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(GOLD);
        main.add(heading, BorderLayout.NORTH);

        // A long seat list wraps and scrolls. The same text goes into the file.
        JTextArea details = new JTextArea(ticket);
        details.setEditable(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        details.setFont(new Font("Arial", Font.PLAIN, 17));
        details.setBackground(new Color(255, 249, 238));
        details.setForeground(DARK_RED);
        details.setMargin(new Insets(18, 22, 18, 22));
        details.setCaretPosition(0);
        main.add(new JScrollPane(details), BorderLayout.CENTER);

        JPanel actions = new JPanel(new GridLayout(1, 2, 14, 0));
        actions.setOpaque(false);
        actions.setPreferredSize(new Dimension(420, 42));
        JButton save = new JButton("Save Ticket (.txt)");
        save.setForeground(DARK_RED);
        save.setBackground(GOLD);
        save.addActionListener(e -> saveTicket());

        JButton done = new JButton("Done");
        done.setForeground(Color.WHITE);
        done.setBackground(RED);
        done.addActionListener(e -> dispose());
        actions.add(save);
        actions.add(done);
        main.add(actions, BorderLayout.SOUTH);
        add(main);
        setMinimumSize(new Dimension(460, 440));
        setSize(570, 630);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    static String buildTicket(Payment payment) {
        Booking booking = payment.getBooking();
        String text = "CinemaGo     /     " + payment.getBookingId()
                + "\nPayment successful!\n\n"
                + "Customer: " + payment.getCustomer().getFullName()
                + "\nMovie: " + booking.getMovie().getMovieName()
                + "\nDate: " + booking.getBookingDate()
                + "\nShowtime: " + booking.getShowtime()
                + "\nSeats: " + String.join(", ", booking.getSelectedSeats())
                + "\nTickets: " + booking.getTotalTickets()
                + "\n\nPayment method: " + payment.getMethod()
                + "\nTotal paid: RM" + payment.getTotal();
        if (Payment.CASH.equals(payment.getMethod())) {
            text += "\nCash received: RM" + payment.getAmountReceived()
                    + "\nChange: RM" + payment.getChange();
        }
        return text;
    }

    private void saveTicket() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(payment.getBookingId() + ".txt"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION)
            return;
        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase(java.util.Locale.ROOT).endsWith(".txt")) {
            file = new File(file.getPath() + ".txt");
        }
        if (file.exists() && JOptionPane.showConfirmDialog(this,
                "Replace the existing file?", "Save Ticket",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION)
            return;
        try {
            Files.write(file.toPath(), ticket.getBytes(StandardCharsets.UTF_8));
            JOptionPane.showMessageDialog(this, "Ticket saved successfully.");
        } catch (IOException | SecurityException ex) {
            JOptionPane.showMessageDialog(this, "Could not save the ticket. Choose another location.",
                    "Save failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
