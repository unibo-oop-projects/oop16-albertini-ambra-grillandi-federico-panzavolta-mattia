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
import controller.SetUserImpl;

/**
 * The GUI to initialize the owner's password.
 */
public class SetPassword extends JDialog {

    private static final long serialVersionUID = -7992526992229229393L;
    private static final String ERROR_MESSAGE = "Invalid Imput";
    private static final String TITLE = "Set password for the owner";

    private final JLabel textOne = new JLabel("Enter password:");
    private final JLabel textTwo = new JLabel("Re-enter password:");

    private final JPasswordField password = new JPasswordField(15);
    private final JPasswordField verifyPassword = new JPasswordField(15);

    private final JLabel passwordError = new JLabel(ERROR_MESSAGE);
    private final JLabel verifyPasswordError = new JLabel(ERROR_MESSAGE);

    private final JButton submit = new JButton("submit");

    /**
     * Build the standard GUI.
     */
    public SetPassword() {
        super();

        //Set dialog's title
        this.setTitle(TITLE);

        //Set layout and background color for the dialog
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        //Add component to dialog
        this.getContentPane().add(this.centralPanel(), BorderLayout.CENTER);
        this.getContentPane().add(this.submit, BorderLayout.SOUTH);

        //Add actionListener to submit button
        this.submit.addActionListener(this.listenerForSubmit());

        //Fix last setting
        this.pack();
        this.setModalityType(JDialog.DEFAULT_MODALITY_TYPE);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private ActionListener listenerForSubmit() {
        return new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent arg0) {
                if (password.getPassword() == verifyPassword.getPassword()) {
                    try {
                        new SetUserImpl().ownerPassword(new String(password.getPassword()));
                        setVisible(false);
                    } catch (PasswordException e) {
                        passwordNotCorrect();
                    }
                } else {
                    passwordNotCorrect();
                }
            }
        };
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

        //Set passwordError and verifyPasswordError' setting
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

    public static void main(String[] args) {
        new SetPassword();
    }
}
