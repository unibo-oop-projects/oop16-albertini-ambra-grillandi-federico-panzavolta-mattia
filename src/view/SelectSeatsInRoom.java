package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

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
    private final JPanel northenPanel;

    public SelectSeatsInRoom(final int selectedRoom) { //deve passarmi anche il numero di posti selezionati oppure richiamo un metodo apposta
        super();

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set layout and background color for the panel
        this.panel.setLayout(new BorderLayout());
        this.panel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.WHITE);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Select the projection you like",
                TitledBorder.CENTER, TitledBorder.TOP);
        this.panel.setBorder(b2);

        //Insert the component to the panel
        this.northenPanel = this.northPanel(selectedRoom);
        this.panel.add(this.northenPanel, BorderLayout.NORTH);

        //Fix last setting
        this.setTitle("Select Seats");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(this.panel);
        this.setVisible(true);
    }

    private JPanel centerPanel() { /*CONTROLLA PERCHE' NON DIVENTA SUBITO BIANCO IN ALCUNI TASTI;
    GUARDA SE CON DUE MAPPE FUNIONA IL NON POTER CAMBIARE SERATA ( AL MASSIMO SE QUANDO PROVI A CAMBIARE SERATA ALMENO CHE
    NON CAMBIANO I POSTI SELEZIONATI, IL CHE VORREBBE DIRE CHE PUOI SEELEZIONARE L'ALTRO TASTO MA CHE COMUNQUE IL PANNELLO
    NORD E' DIASBILITATO) COMUNQUE E' MEGLIO CHE SI DISABILITI
    GUARDA PERCHE' NON SI DISABILITA IL PANNELLO SOPRA;*/
        //Create the central panel
        final JPanel centralPanel = new JPanel();

        //Ottengo la lista di mappe di posti per ogni serata con un metodo che non so e salvo in una variabile
        final Map<String, List<Boolean>> selectedProjection =  new HashMap<>(); //= Metodo da cui ottengo la lista.get(this.selectedProjection);
        final List<Boolean> bool = new ArrayList<>();
        bool.add(true);
        bool.add(false);
        bool.add(true);
        bool.add(false);
        bool.add(true);
        bool.add(false);
        bool.add(true);
        bool.add(false);
        bool.add(true);
        bool.add(false);
        selectedProjection.put("A", bool);
        selectedProjection.put("B", bool);
        selectedProjection.put("C", bool);
        selectedProjection.put("D", bool);

        final int x = selectedProjection.size();
        final int y = selectedProjection.get(selectedProjection.keySet().iterator().next()).size();

        //Set layout and background color for the panel
        centralPanel.setLayout(new GridLayout(x, y));
        centralPanel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.WHITE);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Select the seats you want "
                + "ONCE YOU SELECT ONE, YOU CAN'T CHANGE THE PROJECTION ANYMORE",
                TitledBorder.CENTER, TitledBorder.TOP);
        centralPanel.setBorder(b2);

        //Insert one button for each seats in the room
        for (final Map.Entry<String, List<Boolean>> entry : selectedProjection.entrySet()) {
            final String fila = new String("F" + entry.getKey());
            for (int i = 0; i < y; i++) {
                final JButton button = new JButton(fila + "\nP" + i);
                button.setName(String.valueOf(i));
                button.setForeground(Color.WHITE);
                if (entry.getValue().get(i).booleanValue()) {
                    button.addActionListener(new ActionListener() {

                        @Override
                        public void actionPerformed(final ActionEvent arg0) {
                            final int position = Integer.parseInt(button.getName());
                            northenPanel.setEnabled(false);
                            final List<Boolean> newValue = entry.getValue();
                            newValue.set(position, !newValue.get(position).booleanValue());
                            if (!newValue.get(position).booleanValue()) {
                                button.setForeground(Color.RED);
                            } else {
                                button.setForeground(Color.WHITE);
                            }
                            System.out.println("Change value of " + button.getText());
                            entry.setValue(newValue);
                        }
                    });
                } else {
                    button.setEnabled(false);
                }
                centralPanel.add(button);
            }
        }
        return centralPanel;
    }

    private JPanel northPanel(final int selectedRoom) {
        //Create the norther panel
        final JPanel northPanel = new JPanel();

        //Set layout and background color for the panel
        northPanel.setLayout(new FlowLayout());
        northPanel.setBackground(Color.WHITE);

        //Insert one button for each projection in panel
        final int numProjections = /*new ScreeningControllerImpl().getScreeningList().get(selectedRoom)*/2;
        final ButtonGroup bg = new ButtonGroup();
        for (int i = 0; i < numProjections; i++) {
            final JRadioButton button = new JRadioButton("Serata n° " + (i + 1), false);
            button.setName(String.valueOf(i));
            button.addActionListener(e -> {
                this.setSelectedProjection(Integer.parseInt(button.getName()));
                panel.add(this.centerPanel(), BorderLayout.CENTER);
            });
            bg.add(button);
            northPanel.add(button);
        }
        return northPanel;
    }

    private void setSelectedProjection(final int selectedProjection) {
        this.selectedProjection = selectedProjection;
        System.out.println(this.selectedProjection);
    }

    public static void main(String[] args) {
        new SelectSeatsInRoom(0);
    }

}
