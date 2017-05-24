package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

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
    private static final String TITLE = "Owner Menu";
    private static final String TEXT = "What would you like to do?"; 

    private final ViewImpl view = new ViewImpl();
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

        //Set background color for the panel
        this.panel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b2 = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.black),
                TEXT, TitledBorder.CENTER, TitledBorder.TOP);
        this.panel.setBorder(b2);

        //Add the buttons to panel
        this.panel.add(this.roomManagment);
        this.panel.add(this.balance);
        this.panel.add(this.booking);

        //Add actionListner to the buttons
        this.roomManagment.addActionListener(e -> {
            //Set the GUI not visible and call the view's method roomManagement
            this.setVisible(false);
            this.view.roomManagement();
        });

        this.balance.addActionListener(e -> {
            //Call the view's method cinemaBalance
            this.view.cinemaBalance();
        });

        this.booking.addActionListener(e -> {
            //Set the GUI not visible and call the view's method setDiscount
            this.setVisible(false);
            this.view.setDiscount(false);
        });

        //Fix last setting
        this.setTitle(TITLE);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().add(this.panel);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new OwnerMenu();
    }
}
