package controller;

import static org.junit.Assert.*;

import java.util.List;

import model.Balance;
import model.BalanceImpl;
import model.Cinema;
import model.Film;
import model.FilmImpl;
import model.Room;
import utilities.CreateCinema;
import utilities.Genre;


/**
 * It is the class used to test the controller.
 *
 */
public class Test {

    private static final int LENGTH = 120;
    private static Cinema testCinema = CreateCinema.getCinema();
//  private static Owner testOwner = CreateCinema.getOwner();
    private static Balance testBalance = CreateCinema.getBalance();

    private Controller cont = new ControllerImpl();

    /**
     * Test of Controller.
     */
    @org.junit.Test
    public void testController() {
        // Testing methods that call BookingController methods.
        testDiscountController(1, 0, 0, true);
        testBookingController("Title");
    }

    /**
     * Test of BookingController.
     * @param title the title of the movie they want to see.
     */
    @org.junit.Test
    public void testBookingController(final String title) {
        Film film1 = new FilmImpl("Title", LENGTH, Genre.ACTION, false, false);
        testCinema.buyFilm(film1, testBalance);
        testCinema.addInRoom("Title");
        int pos = cont.searchRoom("Title");
        assertEquals(pos, testCinema.getFilmList().indexOf(film1));
        // Testing getBookedRoom() of BookingController.
//        assertEquals(cont.getBookingB().getBookedRoom(), testCinema.getRoomList().get(0));
        Film film2 = new FilmImpl("Name", LENGTH, Genre.ACTION, false, false);
        testCinema.buyFilm(film2, testBalance);
        testCinema.addInRoom("Name");
        pos = cont.searchRoom("Name");
        assertEquals(pos, testCinema.getFilmList().indexOf(film2));
        // Testing getBookedRoom() of BookingController.
//        assertEquals(cont.getBookingB().getBookedRoom(), testCinema.getRoomList().get(0));
        // CONTINUA
    }

    /**
     * Test of CinemaBalance.
     */
    @org.junit.Test
    public void testCinemaBalance() {
        Double balance = cont.totBalance();
        assertTrue(balance.equals(000));
        Double boxOffice = cont.cinemaBoxOffice();
        assertTrue(boxOffice.equals(000));
        Double expense = cont.cinemaExpense();
        assertTrue(expense.equals(000));
    }

    /**
     * Test of DiscountController.
     * @param nTickets the number of tickets they want to book
     * @param nUnder14 the number of people that are less than 14 years old
     * @param nStudents the number of students that want to go to the cinema
     * @param bool the condition for the test: if we want to test a right discount it is true.
     */
    @org.junit.Test
    public void testDiscountController(final int nTickets, final int nUnder14, final int nStudents, final boolean bool) {
        //Testing checkDiscount().
        assertEquals(cont.checkDiscount(nTickets, nUnder14, nStudents), bool);
    }

    /**
     * Test of FilmController.
     */
    @org.junit.Test
    public void testFilmController(final int room, final String title, final int length, final Genre genre
    		final boolean over14, final boolean is3D, final int filmListSize) {
        List<Film> filmList;
        List<Room> roomList;
        cont.buyNewFilm(room, title, length, genre, over14, is3D);
        assertEquals(testCinema.getFilmList().size(), filmListSize);
        assertEquals(testCinema.getRoomList().isEmpty(), false);
        
        filmList = cont.addFilmList();
        assertEquals(filmList, testCinema.getFilmList());
        roomList = cont.addRoomList();
        assertEquals(roomList, testCinema.getRoomList());

    }

    /**
     * Test of ScreeningController.
     */
    @org.junit.Test
    public void testScreeningController() {

    }

    /**
     * Test of SetUser.
     */
    @org.junit.Test
    public void testSetUser() {

    }
}
