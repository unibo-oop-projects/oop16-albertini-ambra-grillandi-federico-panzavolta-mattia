package view;

/**
 * This is an implementation of the interface View.
 */
public class ViewImpl implements View {


    @Override
    public void cinemaBalance() {
        new CinemaBalance();
    }

    @Override
    public void ownerMenu() {
        new OwnerMenu();
    }

    @Override
    public void roomManagement() {
        new RoomManagment();
    }

    @Override
    public void selectFilm() {
        new SelectFilm();
    }

    @Override
    public void selectSeatsInRoom(final int selectedRoom) {
        new SelectSeatsInRoom(selectedRoom);
    }

    @Override
    public void setDiscount(final boolean online) {
        new SetDiscounts(online);
    }

    @Override
    public void setOwnerPassword() {
        new SetPasswordImpl().listenerForOwner();
    }

    @Override
    public void setStaffPassword() {
        new SetPasswordImpl().listenerForStaff();
    }

    @Override
    public void startingView() {
        new StartingView();
    }

    @Override
    public void verifyOwnerPassword() {
        new VerifyPasswordImpl().listenerForOwner();
    }

    @Override
    public void verifyStaffPassword() {
        new VerifyPasswordImpl().listenerForStaff();
    }
}
