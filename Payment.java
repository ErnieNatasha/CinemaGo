import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.UUID;

public class Payment {
    public static final String CASH = "Cash";
    public static final String CARD = "Debit / Credit Card";
    public static final String WALLET = "E-Wallet";

    private final Booking booking;
    private final Customer customer;
    private final BigDecimal total;
    private final String method;
    private final BigDecimal amountReceived;
    private String bookingId;

    public Payment(Booking booking, Customer customer, String method, String input) {
        this.booking = booking;
        this.customer = customer;
        this.method = method;
        total = BigDecimal.valueOf(booking.getTotalAmount())
                .setScale(2, RoundingMode.HALF_UP);

        if (total.signum() <= 0 || booking.getTotalTickets() < 1
                || booking.getTotalTickets() != booking.getSelectedSeats().size()) {
            throw new IllegalArgumentException("Check the selected seats and ticket quantities.");
        }

        if (CASH.equals(method)) {
            String cash = input == null ? "" : input.trim();
            if (!cash.matches("[0-9]{1,7}(\\.[0-9]{1,2})?")) {
                throw new IllegalArgumentException("Enter a cash amount such as 50 or 50.00.");
            }
            amountReceived = new BigDecimal(cash).setScale(2);
            if (amountReceived.compareTo(total) < 0) {
                throw new IllegalArgumentException("Cash is short by RM"
                        + total.subtract(amountReceived) + ".");
            }
        } else if (CARD.equals(method) || WALLET.equals(method)) {
            amountReceived = total;
        } else {
            throw new IllegalArgumentException("Please select a payment method.");
        }
    }

    public BigDecimal getChange() {
        return amountReceived.subtract(total);
    }

    // Only issue a reference once, after the user chooses Yes.
    public void confirm() {
        if (bookingId != null) {
            throw new IllegalStateException("This payment is already confirmed.");
        }
        LocalDateTime show = LocalDateTime.parse(
                booking.getBookingDate() + "T" + booking.getShowtime());
        if (!show.isAfter(LocalDateTime.now())) {
            throw new IllegalStateException("This show has started. Please select a later show.");
        }
        bookingId = "CG-" + UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase(Locale.ROOT);
    }

    public Booking getBooking() {
        return booking;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getMethod() {
        return method;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public BigDecimal getAmountReceived() {
        return amountReceived;
    }

    public String getBookingId() {
        return bookingId;
    }
}
