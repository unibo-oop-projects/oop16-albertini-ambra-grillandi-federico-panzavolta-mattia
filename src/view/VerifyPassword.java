package view;

import java.awt.BorderLayout;
import java.awt.Color;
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
 * The Abstract class to verify passwords.
 */
public class VerifyPassword extends JDialog {

    private static final long serialVersionUID = 6142786591543372289L;

    private final JLabel text = new JLabel("Insert the correct password:");

    private final JPasswordField password = new JPasswordField(15);

    private final JLabel passwordError = new JLabel("Invalid Imput");

    private final JButton submit = new JButton("Submit");

    /**
     * Build the standard GUI to verify passwords.
     * This constructor is without the application of method setVisible;
     * if you want that this GUI became visible, call one method of this class,
     * to associate an action listener at submit button.
     */
    public VerifyPassword() {
        super();

        //Set layout and background color for panel
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        //Add component to dialog
        this.getContentPane().add(this.centralPanel(), BorderLayout.CENTER);
        this.getContentPane().add(this.submit, BorderLayout.SOUTH);

        //Fix last setting
        this.setTitle("Enter the correct password");
        this.setModalityType(JDialog.DEFAULT_MODALITY_TYPE);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE); //DO_NOTHING_ON_CLOSE
        this.pack();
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
     * This method set the action listener for control the owner's password.
     */
    public void listenerForOwner() {
        this.submit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                try {
                    System.out.println("Owner");
                    new SetOwner().insertPassword(new String(password.getPassword()));
                    setVisible(false);
                    new RoomManagment();
                } catch (PasswordException e1) {
                    passwordNotCorrect();
                }
            }
        });
        this.setVisible(true);
    }

    /**
     * This method set the action listener for control the staff's password.
     */
    public void listenerForStaff() {
        this.submit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                try {
                    System.out.println("Staff");
                    new SetStaff().insertPassword(new String(password.getPassword()));
                    setVisible(false);
                    new SetDiscounts(false);
                } catch (PasswordException e1) {
                    passwordNotCorrect();
                }
            }
        });
        this.setVisible(true);
    }

    private void passwordNotCorrect() {
        this.password.setText(null);
        this.passwordError.setVisible(true);
    }
}