
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

public class MovieDisplay extends JFrame {

    private ArrayList<Movie> movieList;
    private JList<Movie> movieJList;

    // CinemaGo Theme Colors
    private final Color DARK_RED = new Color(35, 12, 20);
    private final Color RED = new Color(150, 25, 40);
    private final Color GOLD = new Color(220, 165, 65);
    private final Color LIGHT_BG = new Color(250, 247, 244);
    private final Color WHITE = Color.WHITE;

    public MovieDisplay() {

        movieList = new ArrayList<>();

        // Add movie objects
        // Format: Adult, Children, Student, OKU

        movieList.add(new Movie("Avengers: Doomsday",
                "Action / Adventure / Sci-Fi",
                "2hr 30 mins", "English",
                15.00, 10.00, 12.00, 10.00));

        movieList.add(new Movie("The Angry Birds Movie 3",
                "Action / Animation / Comedy",
                "1hr 36 mins", "English",
                15.00, 10.00, 12.00, 10.00));

        movieList.add(new Movie("Takluk 2: OP Daulat",
                "Action / Drama",
                "2hr 00 mins", "Bahasa Melayu",
                15.00, 10.00, 12.00, 10.00));

        movieList.add(new Movie("Godzilla Minus Zero",
                "Action / Science Fiction",
                "2hr 15 mins", "Japanese",
                15.00, 10.00, 12.00, 10.00));

        movieList.add(new Movie("Dune: Part Three",
                "Action / Adventure / Science Fiction",
                "2hr 31 mins", "English",
                15.00, 10.00, 12.00, 10.00));

        movieList.add(new Movie("Makkal Kaavalan",
                "Action / Drama / Thriller",
                "2hr 24 mins", "Tamil",
                15.00, 10.00, 12.00, 10.00));

        displayMovies();
    }

    // =================================
    // VIEW AVAILABLE MOVIES
    // =================================

    private void displayMovies() {

        setTitle("CinemaGo - Available Movies");
        setSize(650, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(LIGHT_BG);
        mainPanel.setBorder(
                new EmptyBorder(20, 25, 20, 25));

        // =================================
        // HEADER
        // =================================

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(
                new BoxLayout(headerPanel, BoxLayout.Y_AXIS));

        headerPanel.setBackground(DARK_RED);
        headerPanel.setBorder(
                new EmptyBorder(20, 10, 20, 10));

        JLabel logoTitle = new JLabel("CinemaGo");

        logoTitle.setFont(
                new Font("Arial", Font.BOLD, 30));

        logoTitle.setForeground(GOLD);
        logoTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heading = new JLabel("AVAILABLE MOVIES");

        heading.setFont(
                new Font("Arial", Font.BOLD, 21));

        heading.setForeground(WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Choose your favourite movie");

        subtitle.setFont(
                new Font("Arial", Font.PLAIN, 13));

        subtitle.setForeground(new Color(230, 210, 210));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(logoTitle);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(subtitle);

        // =================================
        // MOVIE LIST
        // =================================

        DefaultListModel<Movie> model = new DefaultListModel<>();

        for (Movie movie : movieList) {
            model.addElement(movie);
        }

        movieJList = new JList<>(model);

        movieJList.setFont(
                new Font("Arial", Font.PLAIN, 15));

        movieJList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        movieJList.setFixedCellHeight(85);

        movieJList.setBackground(LIGHT_BG);
        movieJList.setSelectionBackground(
                new Color(245, 225, 190));

        movieJList.setSelectionForeground(DARK_RED);

        // Custom Movie Display
        movieJList.setCellRenderer(
                new DefaultListCellRenderer() {

                    @Override
                    public Component getListCellRendererComponent(
                            JList<?> list,
                            Object value,
                            int index,
                            boolean isSelected,
                            boolean cellHasFocus) {

                        JLabel label = (JLabel) super.getListCellRendererComponent(
                                list, value, index,
                                isSelected, cellHasFocus);

                        Movie movie = (Movie) value;

                        label.setText(
                                "<html><div style='padding:5px;'>"
                                        + "<b>" + movie.getMovieName() + "</b>"
                                        + "<br><font color='#777777' size='3'>"
                                        + movie.getGenre()
                                        + "</font>"
                                        + "<br><font color='#777777' size='3'>"
                                        + movie.getDuration()
                                        + " | " + movie.getLanguage()
                                        + "</font></div></html>");

                        label.setFont(
                                new Font("Arial", Font.PLAIN, 15));

                        label.setBorder(
                                new CompoundBorder(
                                        new MatteBorder(
                                                0, 0, 1, 0,
                                                new Color(225, 215, 205)),
                                        new EmptyBorder(5, 12, 5, 12)));

                        label.setOpaque(true);

                        if (isSelected) {
                            label.setBackground(
                                    new Color(245, 225, 190));
                            label.setForeground(DARK_RED);
                        } else {
                            label.setBackground(WHITE);
                            label.setForeground(DARK_RED);
                        }

                        return label;
                    }
                });

        JScrollPane scrollPane = new JScrollPane(movieJList);

        scrollPane.setBorder(
                new LineBorder(
                        new Color(220, 205, 190), 1));

        scrollPane.getViewport().setBackground(WHITE);

        // =================================
        // BUTTONS
        // =================================

        JButton selectButton = new JButton("Select Movie");

        selectButton.setFont(
                new Font("Arial", Font.BOLD, 14));

        selectButton.setBackground(RED);
        selectButton.setForeground(WHITE);

        selectButton.setFocusPainted(false);
        selectButton.setBorderPainted(false);
        selectButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        selectButton.setPreferredSize(
                new Dimension(160, 42));

        selectButton.addActionListener(e -> selectMovie());

        JButton backButton = new JButton("Back to Home");

        backButton.setFont(
                new Font("Arial", Font.BOLD, 14));

        backButton.setBackground(GOLD);
        backButton.setForeground(DARK_RED);

        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        backButton.setPreferredSize(
                new Dimension(140, 42));

        backButton.addActionListener(e -> dispose());

        // Button Panel
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10));

        buttonPanel.setBackground(LIGHT_BG);

        buttonPanel.add(backButton);
        buttonPanel.add(selectButton);

        // Add Components
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    // =================================
    // SELECT MOVIE
    // =================================

    private void selectMovie() {

        Movie selectedMovie = movieJList.getSelectedValue();

        if (selectedMovie == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a movie first!",
                    "No Movie Selected",
                    JOptionPane.WARNING_MESSAGE);

        } else {

            // Create custom dialog
            JDialog dialog = new JDialog(
                    this,
                    "CinemaGo - Movie Selected",
                    true);

            dialog.setSize(400, 350);
            dialog.setLocationRelativeTo(this);
            dialog.setLayout(new BorderLayout());

            // Header
            JPanel header = new JPanel();
            header.setBackground(DARK_RED);
            header.setLayout(new GridLayout(2, 1));
            header.setBorder(
                    BorderFactory.createEmptyBorder(15, 10, 15, 10));

            JLabel title = new JLabel(
                    "MOVIE SELECTED!",
                    SwingConstants.CENTER);

            title.setFont(
                    new Font("Arial", Font.BOLD, 21));

            title.setForeground(GOLD);

            JLabel subtitle = new JLabel(
                    "Your movie has been selected successfully.",
                    SwingConstants.CENTER);

            subtitle.setFont(
                    new Font("Arial", Font.PLAIN, 12));

            subtitle.setForeground(Color.WHITE);

            header.add(title);
            header.add(subtitle);

            // Movie Information
            // Display movie details without ticket prices

            JPanel infoPanel = new JPanel();
            infoPanel.setLayout(new GridLayout(4, 1, 5, 10));
            infoPanel.setBackground(LIGHT_BG);

            infoPanel.setBorder(
                    BorderFactory.createEmptyBorder(20, 25, 20, 25));

            JLabel movieName = new JLabel(
                    "Movie: " + selectedMovie.getMovieName());

            JLabel genre = new JLabel(
                    "Genre: " + selectedMovie.getGenre());

            JLabel duration = new JLabel(
                    "Duration: " + selectedMovie.getDuration());

            JLabel language = new JLabel(
                    "Language: " + selectedMovie.getLanguage());

            movieName.setFont(new Font("Arial", Font.BOLD, 14));
            genre.setFont(new Font("Arial", Font.PLAIN, 14));
            duration.setFont(new Font("Arial", Font.PLAIN, 14));
            language.setFont(new Font("Arial", Font.PLAIN, 14));

            movieName.setForeground(DARK_RED);
            genre.setForeground(Color.DARK_GRAY);
            duration.setForeground(Color.DARK_GRAY);
            language.setForeground(Color.DARK_GRAY);

            infoPanel.add(movieName);
            infoPanel.add(genre);
            infoPanel.add(duration);
            infoPanel.add(language);

            // OK Button
            JButton okButton = new JButton("OK");

            okButton.setFont(
                    new Font("Arial", Font.BOLD, 14));

            okButton.setBackground(GOLD);
            okButton.setForeground(DARK_RED);
            okButton.setFocusPainted(false);
            okButton.setBorderPainted(false);

            okButton.addActionListener(e -> dialog.dispose());

            JPanel buttonPanel = new JPanel();
            buttonPanel.setBackground(LIGHT_BG);
            buttonPanel.setBorder(
                    BorderFactory.createEmptyBorder(0, 10, 15, 10));

            buttonPanel.add(okButton);

            dialog.add(header, BorderLayout.NORTH);
            dialog.add(infoPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);

            dialog.setVisible(true);
        }
    }

}
