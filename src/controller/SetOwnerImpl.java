package controller;

/**
 * Implementation of SetOwner.
 *
 */
public class SetOwnerImpl implements SetOwner {

    /**
     * It looks at the owner's password.
     * If it is null, the method set a new password.
     * If the password is wrong, it throws an exception.
     */
    @Override
    public void password(final Owner owner) throws PasswordException {
        String pwd = new String();
        if (owner.getPassword().equals(null)) {
            owner.setPassword(pwd);
        } else {
            if (!owner.getPassword().equals(pwd)) {
                throw new PasswordException();
            }
        }
    }

}
