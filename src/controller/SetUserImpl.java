package controller;

import view.InsertPasswordImpl;
import view.SetDiscountsImpl;

/**
 * Implementation of SetUser.
 *
 */
public class SetUserImpl implements SetUser {

    /*@Override
    public void setOwner() {
        InsertPasswordImpl passwordGUI = new InsertPasswordImpl();
    }*/

    /**
     * It looks at the owner's password.
     * If it is null, the method set a new password.
     * If the password is wrong, it throws an exception.
     */
    @Override
    public void ownerPassword(final Owner owner, final String password) throws PasswordException {
        String pwd = new String();
        if (owner.getPassword().equals(null)) {
            owner.setPassword(password);
        } else {
            if (!owner.getPassword().equals(password)) {
                throw new PasswordException();
            }
        }
    }

    /*@Override
    public void setClient() {
        SetDiscountsImpl discountGUI = new SetDiscountsImpl();
    }*/


}
