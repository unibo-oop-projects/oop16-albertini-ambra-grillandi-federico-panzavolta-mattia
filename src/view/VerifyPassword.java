package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;

/**
 * The Abstract class to verify passwords.
 */
public abstract class VerifyPassword extends JDialog {

    private static final long serialVersionUID = 6142786591543372289L;

    private final JLabel text = new JLabel("Insert the correct password:");
    private final JPasswordField password = new JPasswordField(15);
    private final JLabel passwordError = new JLabel("Invalid Imput");
    private final JButton submit = new JButton("Submit");

    /**
     * Build the standard GUI to verify passwords.
     * This constructor is without the application of method setVisible;
     * if you want your extension of this GUI became visible, call that method.
     */
    public VerifyPassword() {
        super();

        //Set layout and background color for panel
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        //Add component to dialog
        this.getContentPane().add(this.centralPanel(), BorderLayout.CENTER);
        this.getContentPane().add(this.submit, BorderLayout.SOUTH);

        //this.submit.addActionListener(this.listenerForSubmit());
        this.submit.addActionListener(this.listenerForSubmit());

        //Fix last setting
        this.setTitle("Enter the correct password");
        this.setModalityType(JDialog.DEFAULT_MODALITY_TYPE);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE); //DO_NOTHING_ON_CLOSE
        this.pack();
        this.setVisible(true);
    }

    private JPanel centralPanel() {
        final JPanel centralPanel = new JPanel();

        //Add component to panel
        centralPanel.add(text);
        centralPanel.add(password);
        centralPanel.add(passwordError);

        //Set passwordError's setting
        this.passwordError.setForeground(Color.RED);
        this.passwordError.setVisible(false);

        return centralPanel;
    }

    /**
     * @return the password
     */
    protected JPasswordField getPassword() {
        return this.password;
    }

    /**
     * @return the ActionListener for the submit button
     */
    protected abstract ActionListener listenerForSubmit();

    /**
     * This method set null the JPasswordText area and set true the error message, if the passwords is not equally.
     */
    protected void passwordNotCorrect() {
        this.getPassword().setText(null);
        this.passwordError.setVisible(true);
    }
}
