package controller;

import utilities.CreateCinema;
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
    public void ownerPassword(final String password) throws PasswordException {
        String pwd = new String();
        if (CreateCinema.getOwner().getPassword().equals(null)) {
            CreateCinema.getOwner().setPassword(password);
        } else {
            if (!CreateCinema.getOwner().getPassword().equals(password)) {
                throw new PasswordException();
            }
        }
    }

    @Override
    public boolean checkPassword() {
        if (CreateCinema.getOwner().getPassword().equals(null)) {
            return false;
        }
        return true;
    }

    /*@Override
    public void setClient() {
        SetDiscountsImpl discountGUI = new SetDiscountsImpl();
    }*/


}
