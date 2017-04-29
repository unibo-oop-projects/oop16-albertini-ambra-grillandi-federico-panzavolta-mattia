package controller;

import view.InsertPassword;
import view.SetDiscounts;

/**
 * Implementation of SetUser.
 *
 */
public class SetUserImpl implements SetUser {

    /*@Override
    public void setOwner() {
        InsertPasswordImpl passwordGUI = new InsertPasswordImpl();
    }*/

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

    @Override
    public boolean checkPassword(final Owner owner) {
        if (owner.getPassword().equals(null)) {
            return false;
        }
        return true;
    }

    /*@Override
    public void setClient() {
        SetDiscountsImpl discountGUI = new SetDiscountsImpl();
    }*/


}
