/**
 * 
 */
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
    private final JLabel display = new JLabel();
    private final JButton owner = new JButton();
    private final JButton client = new JButton();

    /**
     * Builds a new GUI.
     */
    public StartingView() {
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.owner.setText("Owner");
        this.owner.setForeground(Color.BLACK);
        this.client.setText("Client");
        this.client.setForeground(Color.BLACK);
        this.display.setText("Who you are? Owner or Client?");

        //owner.addActionListener(e -> );
        //client.addActionListener(e -> );

        final JPanel centralPanel = new JPanel();
        centralPanel.setLayout(new FlowLayout());
        centralPanel.setBackground(Color.WHITE);
        centralPanel.add(owner);
        centralPanel.add(client);

        final JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.add(display, BorderLayout.NORTH);
        panel.add(centralPanel, BorderLayout.CENTER);

        this.getContentPane().add(panel);
        this.setVisible(true);
    }
}
