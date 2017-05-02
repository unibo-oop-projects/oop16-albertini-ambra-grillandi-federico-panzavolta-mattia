package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import controller.DiscountControllerImpl;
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

    public SelectSeatsInRoom(final int selectedRoom) { // deve passarmi anche il numero di posti selezionati oppure richiamo un metodo apposta
        this.panel.add(this.northPanel(selectedRoom));

        //Fix last setting
        this.setTitle("Select Seats");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(this.panel);
        this.setVisible(true);
    }

    private JPanel centerPanel() {
        //Create the central panel
        final JPanel centralPanel = new JPanel();

        //Ottengo la lista di mappe di posti per ogni serata con un metodo che non so e salvo in una variabile
        final Map<String, List<Boolean>> selectedProjection = null; //= Metodo da cui ottengo la lista.get(this.selectedProjection);
        final int x = selectedProjection.size();
        final int y = selectedProjection.get(selectedProjection.keySet().iterator().next()).size();
        centralPanel.setLayout(new GridLayout(x, y));

        for (final Map.Entry<String, List<Boolean>> entry : selectedProjection.entrySet()) {
            final String fila = new String("F" + entry/*.getKey()*/);
            for (int i = 0; i < y; i++) {
                final JButton button = new JButton(fila + "\nP" + i);
                button.setForeground(Color.WHITE);
                if (entry.getValue().get(i).booleanValue()) {
                    button.addActionListener(new ActionListener() {

                        @Override
                        public void actionPerformed(final ActionEvent arg0) {
                            final List<Boolean> newValue = entry.getValue();
                            newValue.set(i, !newValue.get(i).booleanValue());
                            if (!newValue.get(i).booleanValue()) {
                                button.setForeground(Color.RED);
                            } else {
                                button.setForeground(Color.WHITE);
                            }
                            entry.setValue(newValue);
                        }
                    });
                } else {
                    button.setEnabled(false);
                }
                centralPanel.add(button);
            }
        }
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
                //this.centerPanel();
            });
            bg.add(button);
            panel.add(button);
        }
        return panel;
    }

    private void setSelectedProjection(final int selectedProjection) {
        this.selectedProjection = selectedProjection;
        System.out.println(this.selectedProjection);
    }

    public static void main(String[] args) {
        new SelectSeatsInRoom(0);
    }

}
