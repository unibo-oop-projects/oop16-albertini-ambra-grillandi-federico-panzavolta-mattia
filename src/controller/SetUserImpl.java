package controller;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import utilities.CreateCinema;

/**
 * Implementation of SetUser.
 *
 */
public abstract class SetUserImpl implements SetUser {

    // It checks the password: if is null, the check is false.
    private boolean check;

    /**
     * It is the constructor of this class.
     */
    public SetUserImpl() {
        if (getPassword() == null) {
            check = false;
        } else {
            check = true;
        }
    }

    @Override
    public void insertPassword(final String password) throws PasswordException {
        if (getPassword() == null) {
            // The password is null, so it is to set.
            setPassword(password);
            savePassword();
            // After setting the password the check is to turn in true.
            check = true;
        } else {
            if (!getPassword().equals(password)) {
                // There is a password but the user inserted the wrong string.
                throw new PasswordException();
            }
        }
    }

    @Override
    public boolean checkPassword() {
        return check;
    }

    @Override
    public void resetPassword() {
        setPassword(null);
        CreateCinema.getCinema().setOwnerPassword(null);
        CreateCinema.getCinema().setStaffPassword(null);
        try (BufferedWriter w = new BufferedWriter(new FileWriter(CreateCinema.FILE_O))) {
            w.flush();
        } catch (final IOException e) {
            System.out.println("ERRORE " + e.getMessage());
        }
    }

    /**
     * It is used to get the owner password or the staff's one.
     *
     * @return the password required.
     */
    protected abstract String getPassword();

    /**
     * It is used to set the owner password or the staff's one.
     *
     * @param password
     *            the string that will be used as password.
     */
    protected abstract void setPassword(String password);

    /**
     * It saves the password in a file.
     */
    protected abstract void savePassword();

    /**
     * It reads the password from file.
     *
     * @return the password.
     */
    protected abstract String readPassword();

}
