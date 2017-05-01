package view;

import java.awt.Color;
import java.awt.FlowLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import controller.FilmControllerImpl;

/**
 * This is the GUI for change a movie into a room.
 */
public class RoomManagment extends JFrame {

    private static final long serialVersionUID = -3605077778726372444L;
    private String selectedRoom;
    private String selectedFilm;
    private final JPanel northPanel = new JPanel();

    public RoomManagment() {
    }

    private JPanel northPanel() {
        //Create the norther panel
        final JPanel panel = new JPanel();

        //Set layout and background color for the panel
        panel.setLayout(new FlowLayout());
        panel.setBackground(Color.WHITE);

        //Insert one button for each room in panel
        List<String> rooms = new FilmControllerImpl().addRoomList();
        //GUARDA IN CLASSI DI AMBRA COME USARE FOREACH E VALUTA SE USARLO IN TUTTE LE CLASSI VIEW
        for (final String room : rooms) {
            final JButton button = new JButton();
            button.setText(room); //SE LE SALE HANNO NOME DIVERSO OK, ALTRIMENTI CI METTO IL NUMERO IN LISTA COME NOME
            button.addActionListener(e -> this.setSelectedRoom(room));
            panel.add(button);
        }
        return panel;
    }

    private void setSelectedRoom(final String selectedRoom) {
        this.selectedRoom = selectedRoom;
    }

    private void setSelectedFilm(final String selectedFilm) {
        this.selectedFilm = selectedFilm;
    }

    private JPanel southPanel() {
        //Create the souther panel
        final JPanel panel = new JPanel();

        //Set layout and background color for the panel
        panel.setLayout(new FlowLayout());
        panel.setBackground(Color.WHITE);

        //Insert one button for each film in panel
        final List<String> films = new FilmControllerImpl().returnTitle();
        for (final String film : films) {
            final JButton button = new JButton();
            button.setText(film);
            button.addActionListener(e -> this.setSelectedFilm(film));
            panel.add(button);
        }
        return panel;
    }

    public static void main(String[] args) {
    }

}
