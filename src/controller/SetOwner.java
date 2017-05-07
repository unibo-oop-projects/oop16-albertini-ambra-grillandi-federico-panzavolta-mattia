package controller;

import utilities.CreateCinema;

/**
 * It extends SetUserImpl setting and getting the password for the owner.
 */
public class SetOwner extends SetUserImpl {

    /**
     * It is the constructor of the class SetOwner.
     */
    public SetOwner() {
        super();
    }

    @Override
    protected String getPassword() {
        return CreateCinema.getOwner().getOwnerPassword();
    }

    @Override
    protected void setPassword(final String password) {
        CreateCinema.getOwner().setOwnerPassword(password);

   }

}
