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
     * @param password the string passed by the user
     * @throws PasswordException if the password is wrong
     */
    void ownerPassword(String password) throws PasswordException;

    /**
     * @return true if the owner has a password, false if the password is null.
     */
    boolean checkPassword();

    /*/**
     * It start the GUI used to set the discount for the ticket.
     *
    void setClient();*/
}
