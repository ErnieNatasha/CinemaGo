import java.util.ArrayList;

public class Booking {

    private Movie movie;
    private String bookingDate;
    private String showtime;
    private ArrayList<String> selectedSeats;

    private int adultQuantity;
    private int childrenQuantity;
    private int studentQuantity;
    private int okuQuantity;

    // Constructor
    public Booking(Movie movie, String bookingDate,
            String showtime,
            ArrayList<String> selectedSeats,
            int adultQuantity,
            int childrenQuantity,
            int studentQuantity,
            int okuQuantity) {

        this.movie = movie;
        this.bookingDate = bookingDate;
        this.showtime = showtime;
        this.selectedSeats = new ArrayList<>(selectedSeats);
        this.adultQuantity = adultQuantity;
        this.childrenQuantity = childrenQuantity;
        this.studentQuantity = studentQuantity;
        this.okuQuantity = okuQuantity;
    }

    // Getter Methods
    public Movie getMovie() {
        return movie;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public String getShowtime() {
        return showtime;
    }

    public ArrayList<String> getSelectedSeats() {
        return new ArrayList<>(selectedSeats);
    }

    public int getAdultQuantity() {
        return adultQuantity;
    }

    public int getChildrenQuantity() {
        return childrenQuantity;
    }

    public int getStudentQuantity() {
        return studentQuantity;
    }

    public int getOkuQuantity() {
        return okuQuantity;
    }

    // Calculate Total Tickets
    public int getTotalTickets() {
        return adultQuantity + childrenQuantity
                + studentQuantity + okuQuantity;
    }

    // Calculate Total Amount
    public double getTotalAmount() {

        return (adultQuantity * movie.getAdultPrice())
                + (childrenQuantity * movie.getChildrenPrice())
                + (studentQuantity * movie.getStudentPrice())
                + (okuQuantity * movie.getOkuPrice());
    }
}
