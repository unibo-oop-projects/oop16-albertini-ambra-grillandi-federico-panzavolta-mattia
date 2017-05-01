package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

import controller.FilmControllerImpl;

/**
 * This is the GUI for change a movie into a room.
 */
public class RoomManagment extends JFrame {

    private static final long serialVersionUID = -3605077778726372444L;
    private static final double WIDTH_PERC = 0.5;
    private static final double HEIGHT_PERC = 0.5;
    private static final int DISTANCE = 5;
    private static final String ERROR_MESSAGE = "Invalid Imput";
    private int selectedRoom;
    private String selectedFilm;
    private boolean is3D;
    private boolean isOver14;

    private final JLabel name = new JLabel("Film's name:");
    private final JTextField nameText = new JTextField(30);
    private final JLabel nameError = new JLabel(ERROR_MESSAGE);

    private final JLabel length = new JLabel("Film's lenght (in minutes):");
    private final JTextField lengthText = new JTextField(3);
    private final JLabel lengthError = new JLabel(ERROR_MESSAGE);

    private final JLabel genre = new JLabel("Film's genre:");
    private final JTextField genreText = new JTextField(15);
    private final JLabel genreError = new JLabel(ERROR_MESSAGE);

    private final JLabel over14 = new JLabel("Film is over14?:"); //usa JRadioButton

    private final JLabel threeDim = new JLabel("Film is 3D?:"); //usa JRadioButton

    private final JLabel cost = new JLabel("Film's cost (Integer number):");
    private final JTextField costText = new JTextField(12);
    private final JLabel costError = new JLabel(ERROR_MESSAGE);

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
        this.panel.add(this.centralPanel(), BorderLayout.CENTER);
        this.panel.add(this.southPanel(), BorderLayout.SOUTH);

        //Fix last setting
        this.setTitle("Manage Cinema");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(this.panel);
        this.setVisible(true);
    }
//MANCA L'INSERIMENTO DI SUBMIT COL SUO LISTNER, BISOGNA INOLTRE SISTEMARE I PULSANTI YES E NO E
//FARE IN MODO CHE O SI INSERISCA UN NUOVO FILM O SI SELEZIONI UNO ESISTENTE.... CENTER ESCLUDE SOUTH!!!!!!!!!!!!!!!!
    private JPanel centralPanel() {
        final JPanel panel = new JPanel();

        //Set border of my panel
        final Border border = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.white),
                "Insert here the parameters to create a new film to associate with the selected room",
                TitledBorder.CENTER, TitledBorder.TOP);
        panel.setBorder(border);

        //Set layout and background color for the panel
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);

        //Set the Component's position in GridBagLayout
        final GridBagConstraints gbc = new GridBagConstraints();

        //Set position of component name
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.insets = new Insets(DISTANCE, 0, 0, DISTANCE * 2);
        panel.add(this.name, gbc);

        //Set position of component nameText
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(this.nameText, gbc);

        //Set position of component nameError
        this.nameError.setForeground(Color.RED);
        this.nameError.setVisible(false);
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(this.nameError, gbc);

        //Set position of component length
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new Insets(DISTANCE * 3, 0, 0, DISTANCE * 2);
        gbc.anchor = GridBagConstraints.LINE_END;
        panel.add(this.length, gbc);

        //Set position of component lengthText
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(this.lengthText, gbc);

        //Set position of component lengthError
        this.lengthError.setForeground(Color.RED);
        this.lengthError.setVisible(false);
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(this.lengthError, gbc);

        //Set position of component genre
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.insets = new Insets(DISTANCE * 3, 0, 0, DISTANCE * 2);
        gbc.anchor = GridBagConstraints.LINE_END;
        panel.add(this.genre, gbc);

        //Set position of component genreText
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(this.genreText, gbc);

        //Set position of component genreError
        this.genreError.setForeground(Color.RED);
        this.genreError.setVisible(false);
        gbc.gridx = 2;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(this.genreError, gbc);

        //Set position of component over14
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.insets = new Insets(DISTANCE, 0, 0, DISTANCE * 2);
        panel.add(this.over14, gbc);

        //Create ButtonGroup for Over14
        final ButtonGroup bgOver14 = new ButtonGroup();

        //Set position of JRadioButton Yes of Over14
        final JRadioButton b1 = new JRadioButton("Yes", false);
        b1.addActionListener(e -> this.setOver14(true));
        bgOver14.add(b1);
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.LINE_END;
        panel.add(b1, gbc);

        //Set position of JRadioButton No of Over14
        final JRadioButton b2 = new JRadioButton("No", false);
        b2.addActionListener(e -> this.setOver14(false));
        bgOver14.add(b2);
        gbc.gridx = 2;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(b2, gbc);

        //Set position of component threeDim
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.insets = new Insets(DISTANCE, 0, 0, DISTANCE * 2);
        panel.add(this.threeDim, gbc);

        //Create ButtonGroup for threeDim
        final ButtonGroup bg3D = new ButtonGroup();

        //Set position of JRadioButton Yes of threeDim
        final JRadioButton b3 = new JRadioButton("Yes", false);
        b3.addActionListener(e -> this.set3D(true));
        bg3D.add(b3);
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.LINE_END;
        panel.add(b3, gbc);

        //Set position of JRadioButton No of threeDim
        final JRadioButton b4 = new JRadioButton("No", false);
        b4.addActionListener(e -> this.set3D(false));
        bg3D.add(b4);
        gbc.gridx = 2;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(b4, gbc);

        //Set position of component cost
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.insets = new Insets(DISTANCE * 3, 0, 0, DISTANCE * 2);
        gbc.anchor = GridBagConstraints.LINE_END;
        panel.add(this.cost, gbc);

        //Set position of component costText
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(this.costText, gbc);

        //Set position of component costError
        this.costError.setForeground(Color.RED);
        this.costError.setVisible(false);
        gbc.gridx = 2;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(this.costError, gbc);

        return panel;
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

    private void set3D(final boolean is3D) {
        this.is3D = is3D;
        System.out.println(this.is3D);
    }

    private void setOver14(final boolean isOver14) {
        this.isOver14 = isOver14;
        System.out.println(this.isOver14);
    }

    private void setSelectedFilm(final String selectedFilm) {
        this.selectedFilm = selectedFilm;
        System.out.println(this.selectedFilm);
    }

    private JPanel southPanel() {
        //Create the souther panel
        final JPanel panel = new JPanel();

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.black);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Choose one of the following titles ONLY "
                + "If you want to project a movie you already have",
                TitledBorder.CENTER, TitledBorder.TOP);
        panel.setBorder(b2);

        //Set layout and background color for the panel
        panel.setLayout(new FlowLayout());
        panel.setBackground(Color.WHITE);

        //Insert one button for each film in panel
        //final List<String> films = new FilmControllerImpl().returnTitles();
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
