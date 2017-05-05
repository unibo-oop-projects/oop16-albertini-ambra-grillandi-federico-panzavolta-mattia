package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.PasswordException;
import controller.SetUserImpl;

/**
 * An extension of SetPassword for setting the staff's password.
 */
public class SetStaffPassword extends SetPassword {

    private static final long serialVersionUID = -6022115818582588251L;
    private static final String TITLE = "Set password for the staff";

    /**
     * Build a GUI to set a password for the staff.
     */
    public SetStaffPassword() {
        super();

        //Set dialog's title and make the GUI visible
        this.setTitle(TITLE);
        this.setVisible(true);
    }

    @Override
    protected ActionListener listenerForSubmit() {
        return new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent arg0) {
                if (getPassword().getPassword() == getVerifyPassword().getPassword()) {
                    try {
                        new SetUserImpl().staffPassword(new String(getPassword().getPassword()));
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

    public static void main(final String... args) {
        new SetStaffPassword();
    }
}