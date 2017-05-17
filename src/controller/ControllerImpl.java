package controller;

import java.util.List;
import java.util.Map;

import model.Film;
import model.Room;
import utilities.CreateCinema;
import utilities.Genre;

/**
 * It is the implementation of Controller interface.
 */
public class ControllerImpl implements Controller {

    private BookingController bookingC;
    private DiscountController discountC;
    private ScreeningController screeningC;
    private SetUser ownerC;
    private SetUser staffC;

    private int nTickets;

    /**
     * This is the constructor of ControllerImpl.
     */
    public ControllerImpl() {
        this.bookingC = new BookingControllerImpl();
        this.discountC = new DiscountControllerImpl();
        this.screeningC = new ScreeningControllerImpl();
        this.ownerC = new SetOwner();
        this.staffC = new SetStaff();
        this.nTickets = 0;
    }

   @Override
    public BookingController getBookingC() {
        return this.bookingC;
    }

    @Override
    public DiscountController getDiscountC() {
        return this.discountC;
    }

    @Override
    public ScreeningController getScreeningC() {
        return this.screeningC;
    }

    @Override
    public SetUser getOwnerC() {
        return this.ownerC;
    }

    @Override 
    public SetUser getStaffC() {
        return this.staffC;
    }

    // They call methods of BookingController.

    @Override
    public int searchRoom(final String filmTitle) throws IllegalArgumentException {
        this.bookingC.searchRoom(filmTitle);
        return CreateCinema.getCinema().getRoomList().indexOf(this.bookingC.getBookedRoom());
    }

    @Override
    public double booking(final boolean isOnline) {
        return bookingC.setBooking(isOnline, this.nTickets, this.discountC.getDiscount());
    }

    // They call methods of CinemaBalance.

    @Override
    public double totBalance() {
        return CinemaBalance.getTotBalance();
    }

    @Override
    public double cinemaBoxOffice() {
        return CinemaBalance.getCinemaBoxOffice();
    }

    @Override
    public double cinemaExpense() {
        return CinemaBalance.getCinemaExpense();
    }

    // It calls methods of DiscountController.

    @Override
    public boolean checkDiscount(final int nTickets, final int nUnder14, final int nStudents) {
        this.nTickets = nTickets;
        return this.discountC.checkDiscount(nTickets, nUnder14, nStudents);
    }

    // They call methods of FilmController.

    @Override
    public List<Film> addFilmList() {
        return FilmController.addFilmList();
    }

    @Override
    public List<Room> addRoomList() {
        return FilmController.addRoomList();
    }

    @Override
    public void setFilmInRoom(final int roomNumber, final String title) throws TitleException {
        FilmController.setFilmInRoom(roomNumber, title);
    }

    @Override
    public void buyNewFilm(final int roomNumber, final String name, final int length, 
            final Genre genre, final boolean over14, final boolean threeDim) 
                    throws NewFilmException {
        FilmController.buyNewFilm(roomNumber, name, length, genre, over14, threeDim);
    }

    @Override
    public List<String> getTitlesList() {
        return FilmController.returnTitles();
    }

    // They use methods of ScreeningController.

    @Override
    public List<Integer> getScreeningList() {
        return this.screeningC.getScreeningList();
    }

    @Override
    public List<Map<Character, List<Boolean>>> getScreeningListForRoom(final int pos) {
        return this.screeningC.getScreeningListForRoom(pos);
    }

    // They use methods of SetUserImpl.

    @Override
    public void insertPasswordForOwner(final String password) throws PasswordException {
         this.ownerC.insertPassword(password);
    }

    @Override
    public void insertPasswordForStaff(final String password) throws PasswordException {
        this.staffC.insertPassword(password);
    }
}
