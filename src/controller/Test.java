package controller;

import static org.junit.Assert.*;

import model.Balance;
import model.BalanceImpl;
import model.Cinema;
import model.FilmImpl;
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
        testBookingController();
    }
    /**
     * Test of BookingController.
     */
    @org.junit.Test
    public void testBookingController() {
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
     */
    @org.junit.Test
    public void testDiscountController() {

    }

    /**
     * Test of FilmController.
     */
    @org.junit.Test
    public void testFilmController() {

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
