package controller;

import utilities.CreateCinema;

/**
 * It extends SetUserImpl setting and getting the password for the staff.
 */
public class SetStaff extends SetUserImpl {

    /**
     * It is the constructor of the class SetStaff.
     */
    public SetStaff() {
        super();
    }

    @Override
    protected String getPassword() {
        return CreateCinema.getOwner().getStaffPassword();
    }

    @Override
    protected void setPassword(final String password) {
        CreateCinema.getOwner().setStaffPassword(password);
    }

}
