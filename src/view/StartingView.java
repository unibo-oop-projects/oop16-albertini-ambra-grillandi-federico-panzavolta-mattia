<<<<<<< HEAD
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
=======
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

        //Add the two button to panel
        this.panel.add(this.owner);
        this.panel.add(this.client);

        //Set details for each button
        this.owner.setFont(new Font("Owner", Font.ITALIC, TEXT_DIMENSION));
        this.owner.setToolTipText("Click here if you are the owner and want to manage the cinema");
        this.owner.setForeground(Color.BLACK);
        this.client.setFont(new Font("Client", Font.ITALIC, TEXT_DIMENSION));
        this.client.setToolTipText("Click here if you want to book tickets for a specific movie");
        this.client.setForeground(Color.BLACK);

        //owner.addActionListener(e -> );
        //client.addActionListener(e -> );

        //Fix last setting
        this.setTitle("Role");
        this.setType(Window.Type.UTILITY); //CONTROLLA SE VA BENE IL TIPO UTILITY
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(panel);
        this.setVisible(true);
    }

    /*public static void main(final String... args) {
        new StartingView();
<<<<<<< HEAD
    }
}
>>>>>>> 0ad4f5725f2474d66fcdbc436fdc92d8840b615d
=======
    }*/
}
>>>>>>> 3d131e6f0e3376f278faf04c849bc1061d92171b
