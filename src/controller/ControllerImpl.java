package controller;

import java.util.List;

import model.Film;
import model.Room;
import utilities.CreateCinema;

/**
 * It is the implementation of Controller interface.
 */
public class ControllerImpl implements Controller {

    private BookingController bookingC;
    private DiscountController discountC;
    private ScreeningController screeningC;
    private SetUser ownerC;
    private SetUser staffC;

    /**
     * This is the constructor of ControllerImpl.
     */
    public ControllerImpl() {
        this.bookingC = new BookingControllerImpl();
        this.discountC = new DiscountControllerImpl();
        this.screeningC = new ScreeningControllerImpl();
        this.ownerC = new SetOwner();
        this.staffC = new SetStaff();
    }

    /**
     * It is the getter for the field bookingC.
     * @return the value of the field bookingC.
     */
    public BookingController getBookingC() {
        return this.bookingC;
    }

    /**
     * It is the getter for the field discountC.
     * @return the value of the field discountC.
     */
    public DiscountController getDiscountC() {
        return this.discountC;
    }

    /**
     * It is the getter for the field screeningC.
     * @return the value of screeningC.
     */
    public ScreeningController getScreeningC() {
        return this.screeningC;
    }

    // They call methods of BookingController.

    @Override
    public int searchRoom(final String filmTitle) throws IllegalArgumentException {
        this.bookingC.searchRoom(filmTitle);
        return CreateCinema.getCinema().getRoomList().indexOf(this.bookingC.getBookedRoom());
    }

    @Override
    public double booking(final boolean isOnline) {
        return bookingC.setBooking(isOnline, this.discountC.getDiscount());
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
    public void buyNewFilm(final int roomNumber, final String name, final int length, 
            final String genre, final boolean over14, final boolean threeDim, final int cost) 
                    throws NewFilmException {
        FilmController.buyNewFilm(roomNumber, name, length, genre, over14, threeDim, cost);
    }

    @Override
    public void setFilmInRoom(final int roomNumber, final String title) throws TitleException {
        FilmController.setFilmInRoom(roomNumber, title);
    }

    @Override
    public List<String> getTitlesList() {
        return FilmController.returnTitles();
    }

    // They use methods of ScreeningController.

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
