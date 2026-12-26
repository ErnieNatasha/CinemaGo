import java.awt.*;
import javax.swing.*;
import java.util.Locale;

public class PaymentPage extends JFrame {
    private final Color DARK_RED = new Color(35, 12, 20);
    private final Color RED = new Color(150, 25, 40);
    private final Color GOLD = new Color(220, 165, 65);
    private final Booking booking;
    private final Customer customer;
    private final JComboBox<String> methodBox = new JComboBox<>(new String[] {
            "Select a method", Payment.CASH, Payment.CARD, Payment.WALLET
    });
    private final JTextField cashField = new JTextField();
    private final JButton payButton = new JButton("Pay Now");

    public PaymentPage(Booking booking, Customer customer, CustomerDetails previous) {
        this.booking = booking;
        this.customer = customer;
        setTitle("CinemaGo - Make Payment");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(0, 20));
        main.setBackground(DARK_RED);
        main.setBorder(BorderFactory.createEmptyBorder(26, 36, 28, 36));
        JLabel heading = label("MAKE PAYMENT", 25, GOLD);
        heading.setHorizontalAlignment(JLabel.CENTER);
        main.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 7));
        form.setOpaque(false);
        form.add(label(booking.getMovie().getMovieName(), 19, Color.WHITE));
        form.add(label(booking.getBookingDate() + "   /   " + booking.getShowtime()
                + "   /   Tickets: " + booking.getTotalTickets(), 16, Color.WHITE));
        form.add(label("Customer: " + customer.getFullName(), 16, Color.WHITE));
        form.add(label(String.format(Locale.ROOT, "Total amount: RM%.2f",
                booking.getTotalAmount()), 22, GOLD));
        form.add(label("Payment method", 16, Color.WHITE));
        methodBox.setFont(new Font("Arial", Font.PLAIN, 16));
        form.add(methodBox);

        JLabel cashLabel = label("Cash received (RM)", 16, Color.WHITE);
        cashField.setFont(new Font("Arial", Font.PLAIN, 16));
        cashLabel.setLabelFor(cashField);
        int cashRow = form.getComponentCount();
        form.add(label("Simulation only. No money will be transferred.", 14, GOLD));
        main.add(form, BorderLayout.CENTER);

        methodBox.addActionListener(e -> {
            boolean cash = Payment.CASH.equals(methodBox.getSelectedItem());
            // Remove both rows from GridLayout so other methods leave no gap.
            if (cash && cashField.getParent() == null) {
                form.add(cashLabel, cashRow);
                form.add(cashField, cashRow + 1);
            } else if (!cash) {
                cashField.setText("");
                form.remove(cashLabel);
                form.remove(cashField);
            }
            form.revalidate();
            form.repaint();
            if (cash)
                cashField.requestFocusInWindow();
        });

        JPanel actions = new JPanel(new GridLayout(1, 2, 14, 0));
        actions.setOpaque(false);
        actions.setPreferredSize(new Dimension(420, 42));
        JButton back = new JButton("Back");
        back.setBackground(GOLD);
        back.setForeground(DARK_RED);
        back.addActionListener(e -> {
            previous.setVisible(true);
            dispose();
        });
        payButton.setBackground(RED);
        payButton.setForeground(Color.WHITE);
        payButton.addActionListener(e -> makePayment());
        actions.add(back);
        actions.add(payButton);
        main.add(actions, BorderLayout.SOUTH);
        add(main);
        getRootPane().setDefaultButton(payButton);
        setMinimumSize(new Dimension(530, 565));
        setSize(570, 590);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JLabel label(String text, int size, Color color) {
        JLabel label = new JLabel(text);
        label.setForeground(color);
        label.setFont(new Font("Arial", size >= 18 ? Font.BOLD : Font.PLAIN, size));
        label.setToolTipText(text);
        return label;
    }

    private void makePayment() {
        if (!payButton.isEnabled())
            return;
        try {
            Payment payment = new Payment(booking, customer,
                    (String) methodBox.getSelectedItem(), cashField.getText());
            String message = "Simulate a payment of RM" + payment.getTotal()
                    + " by " + payment.getMethod() + "?";
            if (Payment.CASH.equals(payment.getMethod())) {
                message += "\nChange: RM" + payment.getChange();
            }
            int answer = JOptionPane.showConfirmDialog(this, message,
                    "Confirm Payment", JOptionPane.YES_NO_OPTION);
            if (answer != JOptionPane.YES_OPTION)
                return;

            payment.confirm();
            payButton.setEnabled(false);
            new BookingConfirmation(payment);
            dispose();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Payment unsuccessful", JOptionPane.WARNING_MESSAGE);
        }
    }
}
