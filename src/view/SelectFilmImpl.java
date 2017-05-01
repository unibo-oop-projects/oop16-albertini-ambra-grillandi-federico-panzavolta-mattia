package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

import controller.BookingControllerImpl;
import controller.FilmControllerImpl;

/**
 * 
 * The view for the selection of movie to watch.
 *
 */
public class SelectFilmImpl extends JFrame {

    private static final long serialVersionUID = 1273760231184206216L;
    private static final double WIDTH_PERC = 0.3;
    private static final double HEIGHT_PERC = 0.15;
    private final JPanel panel = new JPanel();
    private JComboBox<String> cbox;
    private final JButton submit = new JButton("submit");
    private String selectedFilm;

    /**
     * Build a new GUI for choose the movie to watch.
     */
    public SelectFilmImpl() {
        super();

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set layout and background color for the panel
        this.panel.setLayout(new FlowLayout());
        this.panel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.black);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Select the movie you want to see",
                TitledBorder.CENTER, TitledBorder.TOP);
        this.panel.setBorder(b2);

        //Insert the component to the panel
        this.insertFilmList();
        this.panel.add(this.cbox);
        this.panel.add(this.submit);

        //Add actionListener to submit button
        this.submit.addActionListener(e -> {
            new BookingControllerImpl().searchRoom(SelectFilmImpl.this.getSelectedFilm());
            SelectFilmImpl.this.setVisible(false);
            //chiama gui sucessiva
        });

        //Fix last setting
        this.submit.setEnabled(false);
        this.setTitle("Movie");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(this.panel);
        this.setVisible(true);
    }

    private String getSelectedFilm() {
        return this.selectedFilm;
    }

    private void insertFilmList() {
        final List<String> film = new FilmControllerImpl().returnTitle();
        /*final List<String> film = new ArrayList<>();
        film.add(0, "Avatar");
        film.add(1, "BoxOffice");
        film.add(2, "Rocky");
        film.add(3, "Rambo");
        film.add(4, "Ava Addams: The Story");*/
        final String[] jb = new String[film.size()];

        for (int i = 0; i < film.size(); i++) {
            jb[i] = film.get(i);
        }

        this.cbox = new JComboBox<>(jb);
        this.cbox.addActionListener(e -> {
            this.setSelectedFilm((String) cbox.getSelectedItem());
            this.submit.setEnabled(true);
        });

        this.cbox.setBackground(Color.WHITE);
        this.cbox.setSelectedItem(0);
    }

    private void setSelectedFilm(final String selectedFilm) {
        this.selectedFilm = selectedFilm;
    }

    public static void main(final String... args) {
        new SelectFilmImpl();
    }
}
