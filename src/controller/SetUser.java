package controller;

/**
 * This interface will be used to set the owner.
 *
 */
public interface SetUser {

    /**
     * @param owner the cinema's owner
     * @param password the string passed by the user
     * @throws PasswordException if the password is wrong
     */
    void ownerPassword(Owner owner, String password) throws PasswordException;
    /**
     * It is used to start GUI for discounts.
     */
    void setClient();
}
