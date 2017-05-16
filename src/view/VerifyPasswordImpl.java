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

import controller.ControllerImpl;
import controller.PasswordException;

/**
 * The class to verify passwords.
 */
public class VerifyPasswordImpl extends JDialog implements VerifyPassword {

    private static final long serialVersionUID = 6142786591543372289L;
    private static final int ROWS = 1;
    private static final int COLS = 3;
    private static final String TITLE = "Enter the correct password";

    private final ControllerImpl controller = new ControllerImpl();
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
    public VerifyPasswordImpl() {
        super();

        //Set layout and background color for panel
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        //Add component to dialog
        this.getContentPane().add(this.centralPanel(), BorderLayout.CENTER);
        this.getContentPane().add(this.submit, BorderLayout.SOUTH);

        //Fix last setting
        this.setTitle(TITLE);
        this.setModalityType(JDialog.DEFAULT_MODALITY_TYPE);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.pack();
    }

    /**
     * @return the panel to set as central panel.
     */
    private JPanel centralPanel() {
        final JPanel centralPanel = new JPanel();

        //Set layout for panel
        centralPanel.setLayout(new GridLayout(ROWS, COLS));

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
     * This method associate at submit button an ActionListener to verify the owner's password.
     */
    @Override
    public void listenerForOwner() {
        this.submit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                try {
                    System.out.println("Owner");
                    controller.insertPasswordForOwner(new String(password.getPassword()));
                    setVisible(false);
                    new RoomManagment();
                } catch (PasswordException e1) {
                    passwordNotCorrect();
                }
            }
        });
        //Set the GUI visible
        this.setVisible(true);
    }

    /**
     * This method associate at submit button an ActionListener to verify the staff's password.
     */
    @Override
    public void listenerForStaff() {
        this.submit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                try {
                    System.out.println("Staff");
                    controller.insertPasswordForStaff(new String(password.getPassword()));
                    setVisible(false);
                    new SetDiscounts(false);
                } catch (PasswordException e1) {
                    passwordNotCorrect();
                }
            }
        });
        //Set the GUI visible
        this.setVisible(true);
    }

    /**
     * This method set visible the error label and null the text of TextField if password is wrong.
     */
    private void passwordNotCorrect() {
        this.password.setText(null);
        this.passwordError.setVisible(true);
    }
}