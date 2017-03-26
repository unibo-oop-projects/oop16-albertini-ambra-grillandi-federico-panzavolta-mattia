package controller;

/**
 * This interface will be used to set the owner.
 *
 */
public interface SetOwner {

    /**
     * @param owner the cinema's owner
     * @throws PasswordException if the password is wrong
     */
    void password(Owner owner) throws PasswordException;
}
