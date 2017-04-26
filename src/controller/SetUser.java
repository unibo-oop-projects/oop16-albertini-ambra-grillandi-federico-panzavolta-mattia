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
     * @param owner the cinema's owner
     * @param password the string passed by the user
     * @throws PasswordException if the password is wrong
     */
    void ownerPassword(Owner owner, String password) throws PasswordException;

    /*/**
     * It start the GUI used to set the discount for the ticket.
     *
    void setClient();*/
}
