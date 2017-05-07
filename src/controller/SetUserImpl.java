package controller;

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
        if (this.getPassword() == null) {
            this.check = false;
        } else {
            this.check = true;
        }
    }

    @Override
    public void insertPassword(final String password) throws PasswordException {
        if (this.getPassword() == null) {
            // The password is null, so it is to set.
            this.setPassword(password);
            // After setting the password the check is to turn in true.
            this.check = true;
        } else {
            if (!this.getPassword().equals(password)) {
                // There is a password but the user inserted the wrong string.
                throw new PasswordException();
            }
        }
    }

    @Override
    public boolean checkPassword() {
        return this.check;
    }

    /**
     * It is used to get the owner password or the staff's one.
     * @return the password required.
     */
    protected abstract String getPassword();

    /**
     * It is used to set the owner password or the staff's one.
     * @param password the string that will be used as password.
     */
    protected abstract void setPassword(String password);



}
