package view;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import controller.ScreeningControllerImpl;

/**
 * The GUI to choose seats to sit.
 */
public class SelectSeatsInRoom extends JFrame {

    private static final long serialVersionUID = 7378179324290462602L;
    private static final double WIDTH_PERC = 0.5;
    private static final double HEIGHT_PERC = 0.5;
    private int selectedProjection;
    private final JPanel panel = new JPanel();

    public SelectSeatsInRoom(final int selectedRoom) {
    }

    private JPanel northPanel(final int selectedRoom) {
        //Create the norther panel
        final JPanel panel = new JPanel();

        //Set layout and background color for the panel
        panel.setLayout(new FlowLayout());
        panel.setBackground(Color.WHITE);

        //Insert one button for each projection in panel
        final int numProjections = /*new ScreeningControllerImpl().getScreeningList().get(selectedRoom)*/2;
        final ButtonGroup bg = new ButtonGroup();
        for (int i = 0; i < numProjections; i++) {
            final JRadioButton button = new JRadioButton("Serata n° " + (i + 1), false);
            button.setName(String.valueOf(i));
            button.addActionListener(e -> {
                this.setSelectedProjection(Integer.parseInt(button.getName()));
                this.centerPanel();
            });
            bg.add(button);
            panel.add(button);
        }
        return panel;
    }

    private void setSelectedProjection(final int selectedProjection) {
        this.selectedProjection = selectedProjection;
    }

    public static void main(String[] args) {
    }

}
