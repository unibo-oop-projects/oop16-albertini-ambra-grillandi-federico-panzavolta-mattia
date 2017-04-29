package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.Window;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

/**
 * The View launched at the start of application.
 *
 */
public class StartingView extends JFrame {

    private static final long serialVersionUID = 5122287437018348209L;
    private static final double WIDTH_PERC = 0.3;
    private static final double HEIGHT_PERC = 0.15;
    private static final int TEXT_DIMENSION = 14;
    private final JPanel panel = new JPanel();
    private final JButton owner = new JButton("Owner");
    private final JButton client = new JButton("Client");

    /**
     * Builds a new GUI.
     */
    public StartingView() {
        super();

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set layout and background color for the panel
        this.panel.setLayout(new FlowLayout());
        this.panel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.black);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Who you are? Owner or Client?",
                TitledBorder.CENTER, TitledBorder.TOP);
        this.panel.setBorder(b2);

        //Add the two buttons to panel
        this.panel.add(this.owner);
        this.panel.add(this.client);

        //Set details for each button
        this.owner.setFont(new Font("Owner", Font.ITALIC, TEXT_DIMENSION));
        this.owner.setToolTipText("Click here if you are the owner and want to manage the cinema");
        this.owner.setForeground(Color.BLACK);
        this.client.setFont(new Font("Client", Font.ITALIC, TEXT_DIMENSION));
        this.client.setToolTipText("Click here if you want to book tickets for a specific movie");
        this.client.setForeground(Color.BLACK);

        //Add actionListner to the two button
        this.owner.addActionListener(e -> {
            this.setVisible(false);
            new InsertPassword();
        });

        this.client.addActionListener(e -> {
            this.setVisible(false);
            new SetDiscounts();
        });

        //Fix last setting
        this.setTitle("Role");
        this.setType(Window.Type.UTILITY); //CONTROLLA SE VA BENE IL TIPO UTILITY
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(this.panel);
        this.setVisible(true);
    }

    public static void main(final String... args) {
        new StartingView();
    }
}