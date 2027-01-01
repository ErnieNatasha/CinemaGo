
public class Movie {

    private String movieName;
    private String genre;
    private String duration;
    private String language;

    private double adultPrice;
    private double childrenPrice;
    private double studentPrice;
    private double okuPrice;

    // Constructor
    public Movie(String movieName, String genre,
            String duration, String language,
            double adultPrice, double childrenPrice,
            double studentPrice, double okuPrice) {

        this.movieName = movieName;
        this.genre = genre;
        this.duration = duration;
        this.language = language;

        this.adultPrice = adultPrice;
        this.childrenPrice = childrenPrice;
        this.studentPrice = studentPrice;
        this.okuPrice = okuPrice;
    }

    // Getter methods
    public String getMovieName() {
        return movieName;
    }

    public String getGenre() {
        return genre;
    }

    public String getDuration() {
        return duration;
    }

    public String getLanguage() {
        return language;
    }

    public double getAdultPrice() {
        return adultPrice;
    }

    public double getChildrenPrice() {
        return childrenPrice;
    }

    public double getStudentPrice() {
        return studentPrice;
    }

    public double getOkuPrice() {
        return okuPrice;
    }

    @Override
    public String toString() {
        return movieName + " | " + genre;
    }
}
