package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;

import controller.PasswordException;
import controller.SetOwner;
import controller.SetStaff;

/**
 * The Abstract class to initialize passwords.
 */
public class SetPassword extends JDialog {

    private static final long serialVersionUID = -7992526992229229393L;
    private static final String ERROR_MESSAGE = "Invalid Imput";

    private final JLabel textOne = new JLabel("Enter password:");
    private final JLabel textTwo = new JLabel("Re-enter password:");

    private final JPasswordField password = new JPasswordField(15);
    private final JPasswordField verifyPassword = new JPasswordField(15);

    private final JLabel passwordError = new JLabel(ERROR_MESSAGE);
    private final JLabel verifyPasswordError = new JLabel(ERROR_MESSAGE);

    private final JButton submit = new JButton("submit");

    /**
     * Build the standard GUI to setting passwords.
     * This constructor is without the application of method setVisible;
     * if you want that this GUI became visible, call one method of this class,
     * to associate an action listener at submit button.
     */
    public SetPassword() {
        super();

        //Set layout and background color for the dialog
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        //Add component to dialog
        this.getContentPane().add(this.centralPanel(), BorderLayout.CENTER);
        this.getContentPane().add(this.submit, BorderLayout.SOUTH);

        //Fix last setting
        this.pack();
        this.setModalityType(JDialog.DEFAULT_MODALITY_TYPE);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE); //DO_NOTHING_ON_CLOSE
        this.setLocationRelativeTo(null);
    }

    /**
     * This method modify the action listener to set the owner's password.
     */
    public void listenerForOwner() {
        this.submit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent arg0) {
                if (password.getPassword() == verifyPassword.getPassword()) {
                    try {
                        System.out.println("Owner");
                        new SetOwner().insertPassword(new String(password.getPassword()));
                        setVisible(false);
                    } catch (PasswordException e) {
                        passwordNotCorrect();
                    }
                } else {
                    passwordNotCorrect();
                }
            }
        });
        //Set dialog's title and make the GUI visible
        this.setTitle("Set password for the owner");
        this.setVisible(true);
    }

    /**
     * This method modify the action listener to set the staff's password.
     */
    public void listenerForStaff() {
        this.submit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent arg0) {
                if (password.getPassword() == verifyPassword.getPassword()) {
                    System.out.println("Staff");
                    try {
                        new SetStaff().insertPassword(new String(password.getPassword()));
                        setVisible(false);
                    } catch (PasswordException e) {
                        passwordNotCorrect();
                    }
                } else {
                    passwordNotCorrect();
                }
            }
        });
        //Set dialog's title and make the GUI visible
        this.setTitle("Set password for the staff");
        this.setVisible(true);
    }

    private JPanel centralPanel() {
        final JPanel centralPanel = new JPanel();

        //Set layout for panel
        centralPanel.setLayout(new GridLayout(2, 3));

        //Add component to dialog
        centralPanel.add(this.textOne);
        centralPanel.add(this.password);
        centralPanel.add(this.passwordError);
        centralPanel.add(this.textTwo);
        centralPanel.add(this.verifyPassword);
        centralPanel.add(this.verifyPasswordError);

        //Fix passwordError and verifyPasswordError's setting
        this.passwordError.setForeground(Color.RED);
        this.verifyPasswordError.setForeground(Color.RED);
        this.passwordError.setVisible(false);
        this.verifyPasswordError.setVisible(false);

        return centralPanel;
    }

    private void passwordNotCorrect() {
        this.password.setText(null);
        this.verifyPassword.setText(null);
        this.passwordError.setVisible(true);
        this.verifyPasswordError.setVisible(true);
    }
}
