package controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.List;

import model.Cinema;
import model.Film;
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
    // @org.junit.Test
    // public void testController() {
    // // Testing methods of FilmController.
    // // testFilmController();
    // // Testing DiscountController and BookingController.
    // testBookingDiscountController(); // Discount funziona.
    // // Testing SetUser.
    // // testSetUser(); // funziona.
    // }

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

    // /**
    // * Test of CinemaBalance.
    // */
    // @org.junit.Test
    // public void testCinemaBalance() {
    // final Double balance = cont.totBalance();
    // assertTrue(balance.equals(BALANCE));
    // // Double boxOffice = cont.cinemaBoxOffice();
    // // assertTrue(boxOffice.equals(?));
    // // Double expense = cont.cinemaExpense();
    // // assertTrue(expense.equals(?));
    // }

    /**
     * Test of FilmController.
     */
    @org.junit.Test
    public void testFilmController() {
        List<Film> filmList;
        List<Room> roomList;
        List<String> titleList;
        final String errorStr = new String("Error: it does not have to throw an exception");
        String title = new String("Title");
        int length = LENGTH;
        Genre genre = Genre.ACTION;
        int room = 0;
        int filmListSize = 0;
        CreateCinema.setCinema();
        // Testing addFilmList() and addRoomList().
        filmList = cont.addFilmList();
        assertEquals(filmList, testCinema.getFilmList());
        assertTrue(filmList.isEmpty());
        roomList = cont.addRoomList();
        assertEquals(roomList, testCinema.getRoomList());
        assertTrue(roomList.size() == testCinema.getRoomList().size());
        // -- TEST 1 --
        // Testing buyNewFilm() and setFilmInRoom() of FilmController.
        try {
            cont.buyNewFilm(room, title, length, genre, false, false);
            assertEquals(testCinema.getFilmList().size(), 1);
            assertEquals(testCinema.getFilmList().get(room), filmList.get(room));
            assertEquals(testCinema.getRoomList().get(room).getFilm().getName(), title);
            assertEquals(testCinema.getRoomList().get(room).getFilm().getLenght(), length);
            assertEquals(testCinema.getRoomList().get(room).getFilm().getGenre(), genre);
            assertFalse(testCinema.getRoomList().get(room).getFilm().isOver14());
            assertFalse(testCinema.getRoomList().get(room).getFilm().is3D());

        } catch (final NewFilmException e) {
            fail(errorStr);
        }
        // Testing exception.
        try {
            cont.buyNewFilm(2, title, length, genre, false, false);
            fail("This film already exists in the film list");
        } catch (final NewFilmException e) {
            assertEquals(testCinema.getFilmList().size(), 1);
        }
        // Testing addFilmList() and addRoomList().
        filmList = cont.addFilmList();
        assertEquals(filmList, testCinema.getFilmList());
        roomList = cont.addRoomList();
        assertEquals(roomList, testCinema.getRoomList());
        // Testing getTitlesList().
        filmListSize = testCinema.getFilmList().size();
        titleList = cont.getTitlesList();
        assertEquals(titleList.size(), filmListSize);
        assertEquals(titleList.get(filmListSize - 1), title);

        // -- TEST 2 --
        title = "Name";
        length -= 10;
        genre = Genre.FANTASY;
        room = 2;
        // Testing buyNewFilm() and setFilmInRoom() of FilmController.
        try {
            cont.buyNewFilm(room, title, length, genre, false, true);
            assertEquals(testCinema.getFilmList().size(), 2);
            assertEquals(testCinema.getFilmList(), filmList);
            assertEquals(testCinema.getRoomList().get(room).getFilm().getName(), title);
            assertEquals(testCinema.getRoomList().get(room).getFilm().getLenght(), length);
            assertEquals(testCinema.getRoomList().get(room).getFilm().getGenre(), genre);
            assertFalse(testCinema.getRoomList().get(room).getFilm().isOver14());
            assertTrue(testCinema.getRoomList().get(room).getFilm().is3D());
        } catch (final NewFilmException e) {
            System.out.println("errore");
            fail(errorStr);
        }
        // Testing getTitlesList().
        filmListSize = testCinema.getFilmList().size();
        titleList = cont.getTitlesList();
        assertEquals(titleList.size(), filmListSize);
        assertEquals(titleList.get(filmListSize - 1), title);

        // -- TEST 3 --
        title = "Film";
        length = LENGTH;
        genre = Genre.HORROR;
        room = 1;
        // Testing buyNewFilm() and setFilmInRoom() of FilmController.
        try {
            cont.buyNewFilm(room, title, length, genre, true, false);
            assertEquals(testCinema.getFilmList().size(), 3);
            assertEquals(testCinema.getFilmList(), filmList);
            assertEquals(testCinema.getRoomList().get(room).getFilm().getName(), title);
            assertEquals(testCinema.getRoomList().get(room).getFilm().getLenght(), length);
            assertEquals(testCinema.getRoomList().get(room).getFilm().getGenre(), genre);
            assertTrue(testCinema.getRoomList().get(room).getFilm().isOver14());
            assertFalse(testCinema.getRoomList().get(room).getFilm().is3D());
        } catch (final NewFilmException e) {
            fail(errorStr);
        }
        // Testing getTitlesList().
        filmListSize = testCinema.getFilmList().size();
        titleList = cont.getTitlesList();
        assertEquals(titleList.size(), filmListSize);
        assertEquals(titleList.get(filmListSize - 1), title);

        title = testCinema.getFilmList().get(1).getName();
        length = testCinema.getFilmList().get(1).getLenght();
        genre = testCinema.getFilmList().get(1).getGenre();

        // Testing exception.
        try {
            cont.buyNewFilm(3, title, length, genre, testCinema.getFilmList().get(1).isOver14(),
                    testCinema.getFilmList().get(1).is3D());
            fail("This film already exists in the film list");
        } catch (final NewFilmException e) {
            assertEquals(testCinema.getFilmList().size(), 3);
        }
    }

    // /**
    // * Test of ScreeningController.
    // */
    // @org.junit.Test
    // public void testScreeningController() {
    //
    // }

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
