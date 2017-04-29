package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

import controller.SetUserImpl;

/**
 * The GUI to check if the user is really the owner.
 */
public class InsertPassword extends JFrame {

    private static final long serialVersionUID = -7992526992229229393L;
    private static final double WIDTH_PERC = 0.3;
    private static final double HEIGHT_PERC = 0.15;
    private static final String ERROR_MESSAGE = "Invalid Imput";
    private static String TITLE_MESSAGE;
    private final JPanel panel = new JPanel();
    private final JTextField password = new JTextField(20);
    private final JLabel passwordError = new JLabel(ERROR_MESSAGE);
    private final JButton submit = new JButton("submit");

    /**
     * Build the verification GUI.
     */
    public InsertPassword() {
        super();

        //Set GUI's Title
        if (!new SetUserImpl().checkPassword()) {
            InsertPassword.TITLE_MESSAGE = "Enter a password to be set as owner's password";
        } else {
            InsertPassword.TITLE_MESSAGE = "Enter the correct owner password";
        }

        //Create centralPanel
        final JPanel centralPanel = new JPanel();

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set layout and background color for the panels
        this.panel.setLayout(new BorderLayout());
        this.panel.setBackground(Color.WHITE);
        centralPanel.setLayout(new FlowLayout());
        centralPanel.setBackground(Color.WHITE);

        //Set border of my panel
        final Border b1 = BorderFactory.createLineBorder(Color.black);
        final Border b2 = BorderFactory.createTitledBorder(b1, "Enter the owner password",
                TitledBorder.CENTER, TitledBorder.TOP);
        this.panel.setBorder(b2);
        this.submit.setToolTipText("Click here when you're sure for the entered password");

        //Set passwordError' setting
        this.passwordError.setForeground(Color.RED);
        this.passwordError.setVisible(false);

        //Add component to panel
        centralPanel.add(this.password);
        centralPanel.add(this.passwordError);
        this.panel.add(centralPanel, BorderLayout.CENTER);
        this.panel.add(this.submit, BorderLayout.SOUTH);

        //Add actionListener to submit button
        this.submit.addActionListener(this.listenerForSubmit());

        //Fix last setting
        this.setTitle("Password");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().add(this.panel);
        this.setVisible(true);
    }

    private ActionListener listenerForSubmit() {

        return new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                if (password.getText() != null) {
                    try {
                        new SetUserImpl().ownerPassword(password.getText());
                        InsertPassword.this.setVisible(false);
                        new OwnerMenu();
                    } catch (Exception exc) {
                        InsertPassword.this.passwordNotCorrect();
                    }
                } else {
                    InsertPassword.this.passwordNotCorrect();
                }
            }
        };
    }

    private void passwordNotCorrect() {
        password.setText(null);
        passwordError.setVisible(true);
    }

    public static void main(String[] args) {
        new InsertPassword();
    }
}
