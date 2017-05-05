package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;

/**
 * The Abstract class to initialize passwords.
 */
public abstract class SetPassword extends JDialog {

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
     * Build the standard GUI to set passwords.
     * This constructor is without the application of method setVisible;
     * if you want your extension of this GUI became visible, call that method.
     */
    public SetPassword() {
        super();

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
    }

    /**
     * @return the verifyPassword
     */
    public JPasswordField getVerifyPassword() {
        final JPasswordField copyPassword = this.verifyPassword;
        return copyPassword;
    }

    /**
     * @return the password
     */
    public JPasswordField getPassword() {
        final JPasswordField copyPassword = this.password;
        return copyPassword;
    }

    /**
     * @return the ActionListener for the submit button
     */
    protected abstract ActionListener listenerForSubmit();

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

    /**
     * This method set null the JPasswordText area and set true the error message, if the passwords is not equally.
     */
    protected void passwordNotCorrect() {
        this.getPassword().setText(null);
        this.getVerifyPassword().setText(null);
        this.passwordError.setVisible(true);
        this.verifyPasswordError.setVisible(true);
    }
}
