package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

/**
 * The GUI to check if the user is really the owner.
 */
public class InsertPasswordImpl extends JFrame {

    private static final long serialVersionUID = -7992526992229229393L;
    private static final double WIDTH_PERC = 0.3;
    private static final double HEIGHT_PERC = 0.15;
    private final JPanel panel = new JPanel();
    private final JTextField password = new JTextField(20);
    private final JButton submit = new JButton("submit");

    /**
     * Build the verification GUI.
     */
    public InsertPasswordImpl() {
        super();

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set layout and background color for the panel
        this.panel.setLayout(new FlowLayout());
        this.panel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.black);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Enter the owner password",
                TitledBorder.CENTER, TitledBorder.TOP);
        this.panel.setBorder(b2);
        this.submit.setToolTipText("Click here when you're sure for the entered password");

        //Add component to panel
        this.panel.add(this.password);
        this.panel.add(this.submit);

        //Add actionListener to submit button
        this.submit.addActionListener(this.listenerForSubmit());

        //Fix last setting
        this.setTitle("Password");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(panel);
        this.setVisible(true);
    }

    private ActionListener listenerForSubmit() {

        return new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                
            }
        };
    }

    public static void main(String[] args) {
        new InsertPasswordImpl();
    }
}
