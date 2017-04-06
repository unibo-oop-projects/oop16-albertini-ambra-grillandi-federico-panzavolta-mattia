package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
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
    private JComboBox<JButton> cbox;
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
        this.panel.setLayout(new BorderLayout());
        this.panel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.black);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Select the movie you want to see",
                TitledBorder.CENTER, TitledBorder.TOP);
        this.panel.setBorder(b2);

        //this.panel.add(cbox);
        this.panel.add(this.submit, BorderLayout.SOUTH);

        //Fix last setting
        this.setTitle("Movie");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(panel);
        this.setVisible(true);
    }

    private void insertFilmList() {
        List<String> film = new FilmControllerImpl().addFilmList();
        final JButton[] button = new JButton[film.size()];
        //Dire ad ambra di togliere il parametro in imput oppure di fare un altro metodo apposta per la GUI
        //crea pakege utility con le classi comuni per le tre view
        //Cambia parametri Imput per SetUserImpl

        for (int i = 0; i < film.size(); i++) {
            button[i].setText(film.get(i));
            button[i].addActionListener(e -> this.setSelectedFilm(button[i].getText()));
        }

        this.cbox = new JComboBox<>(button);
        cbox.setSelectedItem(2);
    }

    private void setSelectedFilm(final String selectedFilm) {
        this.selectedFilm = selectedFilm;
    }

    public String getSelectedFilm() {
        return this.selectedFilm;
    }

    public static void main(final String... args) {
        new SelectFilmImpl();
    }
}
