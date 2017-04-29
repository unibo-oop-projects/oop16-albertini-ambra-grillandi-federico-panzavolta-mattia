package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.Window;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

/**
 * The GUI used by the owner to manage the cinema.
 */
public class OwnerMenu extends JFrame {

    private static final long serialVersionUID = 2266624406058379531L;
    private static final double WIDTH_PERC = 0.3;
    private static final double HEIGHT_PERC = 0.15;
    private final JPanel panel = new JPanel();
    private final JButton roomManagment = new JButton("Room Managment");
    private final JButton balance = new JButton("Balance");
    private final JButton booking = new JButton("Booking");

    /**
     * Build a new GUI for manage the cinema.
     */
    public OwnerMenu() {
        super();

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set layout and background color for the panel
        this.panel.setLayout(new FlowLayout());
        this.panel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.black);
        final Border b2 = BorderFactory.createTitledBorder(b1, "What would you like to do?",
                TitledBorder.CENTER, TitledBorder.TOP);
        this.panel.setBorder(b2);

        //Add the buttons to panel
        this.panel.add(this.roomManagment);
        this.panel.add(this.balance);
        this.panel.add(this.booking);

        //Add actionListner to the buttons
        this.roomManagment.addActionListener(e -> {
            this.setVisible(false);
            //GUI sucessiva
        });

        this.balance.addActionListener(e -> {
            this.setVisible(false);
            //GUI sucessiva
        });

        this.booking.addActionListener(e -> {
            this.setVisible(false);
            new SetDiscounts();
            /*potrei mettere parametro in ingresso in SetDiscount per chiedere se prenotazione è online o no!
             * da tasto booking di OwnerMenu passo false mentre da tasto Client di StartingView passo true!
             * poi al controller gli passo anche questo ulteriore valore!!!
            */
        });

        //Fix last setting
        this.setTitle("Owner's Menu");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(this.panel);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new OwnerMenu();
    }
}
