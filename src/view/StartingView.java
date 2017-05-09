package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

import controller.SetOwner;
import controller.SetStaff;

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
    private final JButton staff = new JButton("Staff");
    private final JButton client = new JButton("Client");

    /**
     * Builds a new GUI.
     */
    public StartingView() {
        super();

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set background color for the panel
        this.panel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.black);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Who you are? Owner, Staff or Client?",
                TitledBorder.CENTER, TitledBorder.TOP);
        this.panel.setBorder(b2);

        //Add the three buttons to panel
        this.panel.add(this.owner);
        this.panel.add(this.staff);
        this.panel.add(this.client);

        //Set details for each button
        final Font button = new Font("Button", Font.ITALIC, TEXT_DIMENSION);
        this.owner.setFont(button);
        this.owner.setToolTipText("Click here if you are the owner and want to manage the cinema");
        this.staff.setFont(button);
        this.staff.setToolTipText("Click here if you are a memeber of the staff and want to sell tickets");
        this.client.setFont(button);
        this.client.setToolTipText("Click here if you want to book tickets for a specific movie");

        //Add actionListner to the three button
        this.owner.addActionListener(e -> {
            this.verifyPassword();
        });

        this.staff.addActionListener(e -> {
            this.verifyPassword();
            new SetDiscounts(false);
        });

        this.client.addActionListener(e -> {
            this.setVisible(false);
            new SetDiscounts(true);
        });

        //Fix last setting
        this.setTitle("Role");
        this.setType(Window.Type.UTILITY);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(this.panel);
        this.setVisible(true);

        if (!new SetOwner().checkPassword()) {
            new SetOwnerPassword();
        }
        if (!new SetStaff().checkPassword()) {
            new SetStaffPassword();
        }
    }

    private void verifyPassword() {
        final JDialog dialog = new JDialog();
        final JPanel panel = new JPanel();
        final JLabel text = new JLabel("Insert the correct password:");
        final JPasswordField password = new JPasswordField(15);
        final JLabel errorMessage = new JLabel("Invalid Imput");
        final JButton submit = new JButton("Submit");

        //Set dimension and background color
        dialog.setBackground(Color.WHITE);

        //Set errorMessage's setting
        errorMessage.setForeground(Color.RED);
        errorMessage.setVisible(false);

        //Add component to dialog
        dialog.getContentPane().add(panel);
        panel.add(text);
        panel.add(password);
        panel.add(errorMessage);
        panel.add(submit);

        submit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent arg0) {
                
            }
        });

        //Fix last setting
        dialog.setTitle("Enter the correct password");
        dialog.setModalityType(JDialog.DEFAULT_MODALITY_TYPE);
        dialog.setLocationRelativeTo(null);
        dialog.setDefaultCloseOperation(DISPOSE_ON_CLOSE); //DO_NOTHING_ON_CLOSE
        dialog.pack();
        dialog.setVisible(true);
    }

    public static void main(final String... args) {
        new StartingView();
    }
}