package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

import controller.FilmControllerImpl;

/**
 * This is the GUI for change a movie into a room.
 */
public class RoomManagment extends JFrame {

    private static final long serialVersionUID = -3605077778726372444L;
    private static final double WIDTH_PERC = 0.5;
    private static final double HEIGHT_PERC = 0.25;
    private int selectedRoom;
    private String selectedFilm;
    private final JPanel panel = new JPanel();

    /**
     * Build a new GUI for change the movie into a selected room.
     */
    public RoomManagment() {
        super();

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set layout and background color for the panel
        this.panel.setLayout(new BorderLayout());
        this.panel.setBackground(Color.WHITE);

        //Insert the component to the panel
        this.panel.add(this.northPanel(), BorderLayout.NORTH);
        this.panel.add(this.southPanel(), BorderLayout.SOUTH);

        //Fix last setting
        this.setTitle("Manage Cinema");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(this.panel);
        this.setVisible(true);
    }

    private JPanel northPanel() {
        //Create the norther panel
        final JPanel panel = new JPanel();

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.black);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Choose the room where you want to change the movie",
                TitledBorder.CENTER, TitledBorder.TOP);
        panel.setBorder(b2);

        //Set layout and background color for the panel
        panel.setLayout(new FlowLayout());
        panel.setBackground(Color.WHITE);

        //Insert one button for each room in panel
        final int rooms = /*new FilmControllerImpl().addRoomList().size()*/5;
        final ButtonGroup bg = new ButtonGroup();
        for (int room = 0; room < rooms; room++) {
            final JRadioButton button = new JRadioButton("Sala n° " + (room + 1), false);
            button.setName(String.valueOf(room));
            button.addActionListener(e -> this.setSelectedRoom(Integer.parseInt(button.getName())));
            bg.add(button);
            panel.add(button);
        }
        return panel;
    }

    private void setSelectedRoom(final int selectedRoom) {
        this.selectedRoom = selectedRoom;
        System.out.println(this.selectedRoom);
    }

    private void setSelectedFilm(final String selectedFilm) {
        this.selectedFilm = selectedFilm;
        System.out.println(this.selectedFilm);
    }

    private JPanel southPanel() {
        //Create the souther panel
        final JPanel panel = new JPanel();

        //Set layout and background color for the panel
        panel.setLayout(new FlowLayout());
        panel.setBackground(Color.WHITE);

        //Insert one button for each film in panel
        //final List<String> films = new FilmControllerImpl().returnTitle();
        final List<String> films = new ArrayList<>();
        films.add(0, "Avatar");
        films.add(1, "BoxOffice");
        films.add(2, "Rocky");
        films.add(3, "Rambo");
        films.add(4, "Ava Addams: The Story");
        final ButtonGroup bg = new ButtonGroup();

        for (final String film : films) {
            final JRadioButton button = new JRadioButton(film, false);
            button.addActionListener(e -> this.setSelectedFilm(film));
            bg.add(button);
            panel.add(button);
        }
        return panel;
    }

    public static void main(String[] args) {
        new RoomManagment();
    }

}
