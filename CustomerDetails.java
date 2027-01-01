import javax.swing.*;
import java.awt.*;

public class CustomerDetails extends JFrame {

        private final Color DARK_RED = new Color(35, 12, 20);
        private final Color RED = new Color(150, 25, 40);
        private final Color GOLD = new Color(220, 165, 65);
        private final Color WHITE = Color.WHITE;

        private final Booking booking;
        private JTextField nameField;
        private JTextField emailField;
        private JTextField phoneField;

        // Constructor
        public CustomerDetails(Booking booking, BookingSummary previous) {
                this.booking = booking;
                setTitle("CinemaGo - Customer Details");
                setSize(550, 600);
                setLocationRelativeTo(null);
                setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                // Main Panel
                JPanel mainPanel = new JPanel();
                mainPanel.setLayout(new BorderLayout(20, 20));
                mainPanel.setBackground(DARK_RED);

                mainPanel.setBorder(
                                BorderFactory.createEmptyBorder(30, 40, 30, 40));

                // Heading
                JLabel heading = new JLabel(
                                "CUSTOMER DETAILS", JLabel.CENTER);

                heading.setFont(new Font("Arial", Font.BOLD, 25));
                heading.setForeground(GOLD);

                // Form Panel
                JPanel formPanel = new JPanel(
                                new GridLayout(6, 1, 10, 10));

                formPanel.setBackground(DARK_RED);

                // Full Name
                JLabel nameLabel = new JLabel("Full Name");
                nameLabel.setForeground(WHITE);
                nameLabel.setFont(new Font("Arial", Font.BOLD, 15));

                nameField = new JTextField();
                nameField.setFont(new Font("Arial", Font.PLAIN, 15));

                // Email
                JLabel emailLabel = new JLabel("Email Address");
                emailLabel.setForeground(WHITE);
                emailLabel.setFont(new Font("Arial", Font.BOLD, 15));

                emailField = new JTextField();
                emailField.setFont(new Font("Arial", Font.PLAIN, 15));

                // Phone Number
                JLabel phoneLabel = new JLabel("Phone Number");
                phoneLabel.setForeground(WHITE);
                phoneLabel.setFont(new Font("Arial", Font.PLAIN, 15));

                // Phone Number Field
                phoneField = new JTextField();
                phoneField.setFont(new Font("Arial", Font.PLAIN, 15));

                // Add Components
                formPanel.add(nameLabel);
                formPanel.add(nameField);

                formPanel.add(emailLabel);
                formPanel.add(emailField);

                formPanel.add(phoneLabel);
                formPanel.add(phoneField);

                // Button Panel
                JPanel buttonPanel = new JPanel(
                                new GridLayout(1, 2, 15, 10));

                buttonPanel.setBackground(DARK_RED);

                JButton backButton = new JButton("Back");
                JButton continueButton = new JButton("Continue to Payment");

                backButton.setBackground(GOLD);
                backButton.setForeground(DARK_RED);

                continueButton.setBackground(RED);
                continueButton.setForeground(WHITE);

                // Back Button
                backButton.addActionListener(e -> {

                        previous.setVisible(true);
                        dispose();

                });

                // Continue Button
                continueButton.addActionListener(e -> validateCustomer());

                buttonPanel.add(backButton);
                buttonPanel.add(continueButton);

                // Add to Main Panel
                mainPanel.add(heading, BorderLayout.NORTH);
                mainPanel.add(formPanel, BorderLayout.CENTER);
                mainPanel.add(buttonPanel, BorderLayout.SOUTH);

                add(mainPanel);

                setVisible(true);
        }

        // Validate Customer Information
        private void validateCustomer() {

                String name = nameField.getText().trim();
                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();

                // Check Empty Fields
                if (name.isEmpty() || email.isEmpty()
                                || phone.isEmpty()) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Please fill in all customer details.",
                                        "Incomplete Information",
                                        JOptionPane.WARNING_MESSAGE);

                        return;
                }

                // Validate Email
                if (!email.matches(
                                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Please enter a valid email address.",
                                        "Invalid Email",
                                        JOptionPane.ERROR_MESSAGE);

                        return;
                }

                // Validate Phone Number
                if (!phone.matches("[0-9]{10,11}")) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Please enter a valid phone number (10-11 digits).",
                                        "Invalid Phone Number",
                                        JOptionPane.ERROR_MESSAGE);

                        return;
                }

                // Create Customer Object
                Customer customer = new Customer(
                                name,
                                email,
                                phone);

                new PaymentPage(booking, customer, this);
                dispose();
        }
}
