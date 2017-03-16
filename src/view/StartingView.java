package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * The View launched at the start of application.
 *
 */
public class StartingView extends JFrame {

    private static final long serialVersionUID = 5122287437018348209L;
    private static final double WIDTH_PERC = 0.3;
    private static final double HEIGHT_PERC = 0.15;
    private static final double TWO = 2;
    private final JLabel display = new JLabel();
    private final JButton owner = new JButton();
    private final JButton client = new JButton();

    /**
     * Builds a new GUI.
     */
    public StartingView() {
        super();

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set Text and its color for every button and display
        this.owner.setText("Owner");
        this.owner.setForeground(Color.BLACK);
        this.client.setText("Client");
        this.client.setForeground(Color.BLACK);
        this.display.setText("Who you are? Owner or Client?");

        //owner.addActionListener(e -> );
        //client.addActionListener(e -> );

        //Set text, layout and background color for centralPanel
        final JPanel centralPanel = new JPanel();
        centralPanel.setLayout(new FlowLayout());
        centralPanel.setBackground(Color.WHITE);

        //Add the two button to centralPanel
        centralPanel.add(owner);
        centralPanel.add(client);

        //Set text, layout and background color for the main panel
        final JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);

        //Add centralPanel and display to the main panel
        panel.add(display, BorderLayout.NORTH);
        panel.add(centralPanel, BorderLayout.CENTER);

        //Fix last setting
        final int  halfWidth = (int) ((screenSize.getWidth() / TWO) - (screenSize.getWidth() * WIDTH_PERC) / TWO);
        final int  halfHeight = (int) ((screenSize.getHeight() / TWO) - (screenSize.getHeight() * HEIGHT_PERC) / TWO);
        this.setLocation(halfWidth, halfHeight);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.getContentPane().add(panel);
        this.setVisible(true);
    }

    public static void main(final String... args) {
        new StartingView();
    }
}
