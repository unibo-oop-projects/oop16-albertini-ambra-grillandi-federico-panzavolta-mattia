package controller;

import static org.junit.Assert.*;

import model.BalanceImpl;
import model.FilmImpl;
import utilities.CreateCinema;
import utilities.Genre;


/**
 * It is the class used to test the controller.
 *
 */
public class Test {

    /**
     * Test of BookingController.
     */
    @org.junit.Test
    public void testBookingController() {
        CreateCinema.getCinema().buyFilm(new FilmImpl("name", 120, Genre.ACTION, false, false));
        CreateCinema.getCinema().addInRoom("name");
        BookingController testBooking = new BookingControllerImpl();
        assertEquals(testBooking.getBookedRoom(), CreateCinema.getCinema().getRoomList().get(0));
        Double price = testBooking.setBooking(true, 1, 0, 0);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(false, 1, 0, 0);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(true, 10, 0, 0);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(false, 10, 0, 0);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(true, 3, 1, 0);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(false, 3, 1, 0);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(true, 2, 2, 0);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(false, 2, 2, 0);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(true, 3, 0, 1);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(false, 3, 0, 1);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(true, 2, 0, 2);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(false, 2, 0, 2);
        assertTrue(price.equals(10.0));
        price = testBooking.setBooking(false, 2, 1, 1);
        assertTrue(price.equals(10.0));
        //finire esempi
    }

    /**
     * Test of CinemaBalance.
     */
    @org.junit.Test
    public void testCinemaBalance() {
        Double balance = CinemaBalance.getTotBalance();
        assertTrue(balance.equals(000));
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
