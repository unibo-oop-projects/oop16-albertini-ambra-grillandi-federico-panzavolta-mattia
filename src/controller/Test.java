package controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.List;

import model.Cinema;
import model.Film;
import model.FilmImpl;
import model.Owner;
import model.Room;
import utilities.CreateCinema;
import utilities.Genre;

/**
 * It is the class used to test the controller.
 *
 */
public class Test {

    private static final int LENGTH = 120;
    private static final double BALANCE = 10000.00;
    private static final int MAX_TICKETS = 20;
    private static Cinema testCinema = CreateCinema.getCinema();
    private static Owner testOwner = CreateCinema.getOwner();
    // private static Balance testBalance = CreateCinema.getBalance();

    private final Controller cont = new ControllerImpl();

    /**
     * Test of Controller.
     */
    @org.junit.Test
    public void testController() {
        // Testing methods of FilmController.
        testFilmController();
        // Testing DiscountController and BookingController.
        testBookingDiscountController(); // Discount funziona.
        // Testing SetUser.
        // testSetUser(); // funziona.
        testCinemaBalance();
    }

    /**
     * Test of BookingController and DiscountController.
     */
    @org.junit.Test
    public void testBookingDiscountController() {
        final int pos;
        final Double price = 0.0;
        final String errorStr = new String("It can't find the room with that film");
        // Testing checkDiscount().
        assertEquals(cont.checkDiscount(MAX_TICKETS + 1, 2, 1), false);
        assertEquals(cont.checkDiscount(3, 4, 0), false);
        assertEquals(cont.checkDiscount(3, 0, 4), false);
        assertEquals(cont.checkDiscount(3, 2, 3), false);
        assertEquals(cont.checkDiscount(1, 0, 0), true);

        // try {
        // pos = cont.searchRoom("Title");
        // assertEquals(pos, testCinema.getRoomList().indexOf(testCinema.getFilmList().get(0)));
        // } catch (final IllegalArgumentException e) {
        // fail(errorStr);
        // }
        // // Testing the exception.
        // try {
        // pos = cont.searchRoom("123");
        // fail("It had to throw an IllegalArgumentException because this film does not exist");
        // } catch (final IllegalArgumentException e) {
        // testCinema.getFilmList().forEach(film -> {
        // assertFalse(film.getName().equals("123"));
        // });
        // }
        // // Testing getBookedRoom() of BookingController.
        // assertEquals(cont.getBookingC().getBookedRoom(), testCinema.getRoomList().get(0));
        // // Testing booking().
        // price = cont.booking(true);
        // assertTrue(price.equals(?));
        // price = cont.booking(false);
        // assertTrue(price.equals(?));
        // Testing checkDiscount().
        assertEquals(cont.checkDiscount(2, 1, 1), true);
        // try {
        // pos = cont.searchRoom("Name");
        // assertEquals(pos, testCinema.getRoomList().indexOf(testCinema.getFilmList().get(1)));
        // } catch (final IllegalArgumentException e) {
        // fail(errorStr);
        // }
        // assertEquals(cont.getBookingC().getBookedRoom(), testCinema.getRoomList().get(2));
        // // Testing booking().
        // price = cont.booking(true);
        // assertTrue(price.equals(?));
        // price = cont.booking(false);
        // assertTrue(price.equals(?));
        // Testing checkDiscount().
        assertEquals(cont.checkDiscount(3, 0, 2), true);
        // try {
        // pos = cont.searchRoom("Film");
        // assertEquals(pos, testCinema.getRoomList().indexOf(testCinema.getFilmList().get(2)));
        // } catch (final IllegalArgumentException e) {
        // fail(errorStr);
        // }
        // assertEquals(cont.getBookingC().getBookedRoom(), testCinema.getRoomList().get(1));
        // // Testing booking().
        // price = cont.booking(true);
        // assertTrue(price.equals(?));
        // price = cont.booking(false);
        // assertTrue(price.equals(?));
    }

    /**
     * Test of CinemaBalance.
     */
    @org.junit.Test
    public void testCinemaBalance() {
        final Double balance = cont.totBalance();
        assertTrue(balance.equals(BALANCE));
        // Double boxOffice = cont.cinemaBoxOffice();
        // assertTrue(boxOffice.equals(?));
        // Double expense = cont.cinemaExpense();
        // assertTrue(expense.equals(?));
    }

    // /**
    // * Test of FilmController.
    // */
    @org.junit.Test
    public void testFilmController() {
        List<Film> filmList;
        List<Room> roomList;
        final List<String> titleList;
        Film film1;
        final Film film2;
        final Film film3;
        final String errorStr = new String("Error: it does not have to throw an exception");
        final String title = new String("Title");
        final int length = LENGTH;
        final Genre genre = Genre.ACTION;
        final int room = 0;
        final int filmListSize = 0;
        // Testing addFilmList() and addRoomList().
        filmList = cont.addFilmList();
        assertEquals(filmList, testCinema.getFilmList());
        assertTrue(filmList.isEmpty());
        roomList = cont.addRoomList();
        assertEquals(roomList, testCinema.getRoomList());
        assertTrue(roomList.isEmpty());
        // -- TEST 1 --
        film1 = new FilmImpl(title, length, genre, false, false);
        // Testing buyNewFilm() and setFilmInRoom() of FilmController.
        try {
            cont.buyNewFilm(room, title, length, genre, false, false);
            assertEquals(testCinema.getFilmList().size(), 1);
            assertEquals(testCinema.getRoomList().get(room).getFilm(), film1);
        } catch (final NewFilmException e) {
            fail(errorStr);
        }
        // // Testing exception.
        // try {
        // cont.buyNewFilm(2, title, length, genre, false, false);
        // fail("This film already exists in the film list");
        // } catch (NewFilmException e) {
        // assertEquals(testCinema.getFilmList().size(), 1);
        // assertEquals(testCinema.getRoomList().get(2), null);
        // }
        // // Testing addFilmList() and addRoomList().
        // filmList = cont.addFilmList();
        // assertEquals(filmList, testCinema.getFilmList());
        // roomList = cont.addRoomList();
        // assertEquals(roomList, testCinema.getRoomList());
        // // Testing getTitlesList().
        // filmListSize = testCinema.getFilmList().size();
        // titleList = cont.getTitlesList();
        // assertEquals(titleList.size(), filmListSize);
        // assertEquals(titleList.get(filmListSize - 1), film1.getName());
        //
        // // -- TEST 2 --
        // title = "Name";
        // length -= 10;
        // genre = Genre.FANTASY;
        // room = 2;
        // film2 = new FilmImpl(title, length, genre, false, true);
        // // Testing buyNewFilm() and setFilmInRoom() of FilmController.
        // try {
        // cont.buyNewFilm(room, title, length, genre, false, true);
        // assertEquals(testCinema.getFilmList().size(), 2);
        // assertEquals(testCinema.getRoomList().get(room).getFilm(), film2);
        // } catch (NewFilmException e) {
        // fail(errorStr);
        // }
        // // Testing getTitlesList().
        // filmListSize = testCinema.getFilmList().size();
        // titleList = cont.getTitlesList();
        // assertEquals(titleList.size(), filmListSize);
        // assertEquals(titleList.get(filmListSize - 1), film2.getName());
        //
        // // -- TEST 3 --
        // title = "Film";
        // length = LENGTH;
        // genre = Genre.HORROR;
        // room = 1;
        // film3 = new FilmImpl(title, length, genre, true, false);
        // // Testing buyNewFilm() and setFilmInRoom() of FilmController.
        // try {
        // cont.buyNewFilm(room, title, length, genre, true, false);
        // assertEquals(testCinema.getFilmList().size(), 3);
        // assertEquals(testCinema.getRoomList().get(room).getFilm(), film3);
        // } catch (NewFilmException e) {
        // fail(errorStr);
        // }
        // // Testing getTitlesList().
        // filmListSize = testCinema.getFilmList().size();
        // titleList = cont.getTitlesList();
        // assertEquals(titleList.size(), filmListSize);
        // assertEquals(titleList.get(filmListSize - 1), film3.getName());
        // }
        //
        // /**
        // * Test of ScreeningController.
        // */
        // @org.junit.Test
        // public void testScreeningController() {
        //
    }

    /**
     * Test of SetUser.
     */
    @org.junit.Test
    public void testSetUser() {
        String ownerPassword = new String("Password");
        String staffPassword = new String("Staff");
        // Correct passwords
        try {
            cont.insertPasswordForOwner(ownerPassword);
            assertEquals(testOwner.getOwnerPassword(), ownerPassword);
        } catch (final PasswordException e) {
            fail("It throws a PasswordException but owner's password is correct");
        }

        try {
            cont.insertPasswordForStaff(staffPassword);
            assertEquals(testOwner.getStaffPassword(), staffPassword);
        } catch (final PasswordException e) {
            fail("It throws a PasswordException but staff's password is correct");
        }

        ownerPassword = "123";
        staffPassword = "123";
        assertFalse(testOwner.getOwnerPassword() == null);

        // Wrong password
        try {
            cont.insertPasswordForOwner(ownerPassword);
            fail("The owner's password is not correct but the program thinks it is");
        } catch (final PasswordException e) {
            assertFalse(testOwner.getOwnerPassword().equals(ownerPassword));
        }

        try {
            cont.insertPasswordForStaff(staffPassword);
            fail("The staff's password is not correct but the program thinks it is");
        } catch (final PasswordException e) {
            assertFalse(testOwner.getStaffPassword().equals(staffPassword));
        }

        // Testing resetPasswords().
        cont.resetPasswords();
        try {
            cont.insertPasswordForOwner(ownerPassword);
            assertEquals(testOwner.getOwnerPassword(), ownerPassword);
        } catch (final PasswordException e) {
            fail("It throws a PasswordException but owner's password is correct");
        }

        try {
            cont.insertPasswordForStaff(staffPassword);
            assertEquals(testOwner.getStaffPassword(), staffPassword);
        } catch (final PasswordException e) {
            fail("It throws a PasswordException but staff's password is correct");
        }
    }
}
