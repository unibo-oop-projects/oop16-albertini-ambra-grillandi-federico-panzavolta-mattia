package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.PasswordException;
import controller.SetUserImpl;

/**
 * An extension of SetPassword for setting the owner's password.
 */
public class SetOwnerPassword extends SetPassword {
    private static final String TITLE = "Set password for the owner";

    private static final long serialVersionUID = -4567583918142918752L;

    /**
     * Build a GUI to set a password for the owner.
     */
    public SetOwnerPassword() {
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
                        new SetUserImpl().ownerPassword(new String(getPassword().getPassword()));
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
        new SetOwnerPassword();
    }
}