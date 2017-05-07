package controller;

/**
 * Implementation of SetUser.
 *
 */
public abstract class SetUserImpl implements SetUser {

    // It checks the password: if is null, the check is false.
    private boolean check = false;

    @Override
    public void insertPassword(final String password) throws PasswordException {
        if (this.getPassword() == null) {
            // The password is null, so it is to set.
            this.setPassword(password);
            // After setting the password the check is to turn in true.
            this.setCheck(true);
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

    /**
     * It is used to set the check for the password.
     * @param check the value passed to the field check.
     */
    protected void setCheck(final boolean check) {
        this.check = check;
    }


}
