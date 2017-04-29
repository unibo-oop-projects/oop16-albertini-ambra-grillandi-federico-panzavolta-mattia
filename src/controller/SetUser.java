package controller;

/**
 * This interface will be used to set the owner.
 *
 */
public interface SetUser {

   /* /**
     * It start the GUI used to set the owner's password.
     *
    void setOwner();*/

    /**
     * It looks at the owner's password.
     * If it is null, the method set a new password.
     * If the password is wrong, it throws an exception.
     * @param owner the cinema's owner
     * @param password the string passed by the user
     * @throws PasswordException if the password is wrong
     */
    void ownerPassword(Owner owner, String password) throws PasswordException;

    /**
     * @param owner the cinema's owner
     * @return true if the owner has a password, false if the password is null.
     */
    boolean checkPassword(Owner owner);

    /*/**
     * It start the GUI used to set the discount for the ticket.
     *
    void setClient();*/
}
