package controller;

import static org.junit.Assert.*;

import java.util.List;

import model.Balance;
import model.BalanceImpl;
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
    private static Cinema testCinema = CreateCinema.getCinema();
    private static Owner testOwner = CreateCinema.getOwner();
    private static Balance testBalance = CreateCinema.getBalance();

    private Controller cont = new ControllerImpl();

    /**
     * Test of Controller.
     */
    @org.junit.Test
    public void testController() {
        // Testing methods of FilmController.
        int filmListSize = 0;
        testFilmController(0, "Title", LENGTH, Genre.ACTION, false, false, filmListSize);
        filmListSize++;
        testFilmController(2, "Name", LENGTH - 10, Genre.FANTASY, false, true, filmListSize);
        filmListSize++;
        testFilmController(1, "Film", LENGTH, Genre.HORROR, true, false, filmListSize);
        filmListSize++;
        // Testing DiscountController and BookingController.
        testBookingDiscountController();
        // Testing SetUser.
        testSetUser(); // funziona.
    }

    /**
     * Test of BookingController.
     */
    @org.junit.Test
    public void testBookingDiscountController() {
        //Testing checkDiscount().
        assertEquals(cont.checkDiscount(1, 0, 0), true);
        int pos = cont.searchRoom("Title");
        assertEquals(pos, testCinema.getRoomList().indexOf(testCinema.getFilmList().get(0)));
        // Testing getBookedRoom() of BookingController.
        assertEquals(cont.getBookingC().getBookedRoom(), testCinema.getRoomList().get(0));
        //Testing checkDiscount().
        assertEquals(cont.checkDiscount(2, 1, 1), true);
        pos = cont.searchRoom("Name");
        assertEquals(pos, testCinema.getRoomList().indexOf(testCinema.getFilmList().get(1)));
        assertEquals(cont.getBookingC().getBookedRoom(), testCinema.getRoomList().get(2));
        //Testing checkDiscount().
        assertEquals(cont.checkDiscount(3, 0, 2), true);
        pos = cont.searchRoom("Film");
        assertEquals(pos, testCinema.getRoomList().indexOf(testCinema.getFilmList().get(2)));
        assertEquals(cont.getBookingC().getBookedRoom(), testCinema.getRoomList().get(1));
    }

    /**
     * Test of CinemaBalance.
     */
    @org.junit.Test
    public void testCinemaBalance() {
        double d = 10.0;
        Double balance = cont.totBalance();
        assertTrue(balance.equals(d));
        Double boxOffice = cont.cinemaBoxOffice();
        assertTrue(boxOffice.equals(d));
        Double expense = cont.cinemaExpense();
        assertTrue(expense.equals(d));
    }


    /**
     * Test of FilmController.
     * @param room the number of the room in which we want to put the film.
     * @param title of the film.
     * @param length of the film.
     * @param genre of the film.
     * @param over14 : true if the film can't be seen by children, false if it is for all the ages.
     * @param is3D if the film can be screened in 3D or not.
     * @param filmListSize the size of the film list.
     */
    @org.junit.Test
    public void testFilmController(final int room, final String title, final int length, final Genre genre,
                                   final boolean over14, final boolean is3D, final int filmListSize) {
        List<Film> filmList;
        List<Room> roomList;
        List<String> titleList;
        Film film = new FilmImpl(title, length, genre, over14, is3D);
        // Testing buyNewFilm() and setFilmInRoom() of FilmController.
        cont.buyNewFilm(room, title, length, genre, over14, is3D);
        assertEquals(testCinema.getFilmList().size(), filmListSize);
        assertEquals(testCinema.getRoomList().get(room).getFilm(), film);
        // Testing addFilmList() and addRoomList().
        filmList = cont.addFilmList();
        assertEquals(filmList, testCinema.getFilmList());
        roomList = cont.addRoomList();
        assertEquals(roomList, testCinema.getRoomList());
        // Testing getTitlesList().
        titleList = cont.getTitlesList();
        assertEquals(titleList.size(), filmListSize);
        assertEquals(titleList.get(filmListSize - 1), film.getName());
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
        String ownerPassword = new String("Password");
        String staffPassword = new String("Staff");
        // Correct passwords
        try {
            cont.insertPasswordForOwner(ownerPassword);
            assertEquals(testOwner.getOwnerPassword(), ownerPassword);
        } catch (PasswordException e) {
            fail("It throws a PasswordException but password is correct");
        }


        try {
            cont.insertPasswordForStaff(staffPassword);
            assertEquals(testOwner.getStaffPassword(), staffPassword);
        } catch (PasswordException e) {
            fail("It throws a PasswordException but password is correct");
        }

        ownerPassword = "123";
        staffPassword = "123";
        assertFalse(testOwner.getOwnerPassword() == null);

        // Wrong password
        try {
            cont.insertPasswordForOwner(ownerPassword);
            fail("The password is not correct but the program thinks it is");
        } catch (PasswordException e) {
            assertFalse(testOwner.getOwnerPassword().equals(ownerPassword));
        }

        try {
            cont.insertPasswordForStaff(staffPassword);
            fail("The password is not correct but the program thinks it is");
        } catch (PasswordException e) {
            assertFalse(testOwner.getStaffPassword().equals(staffPassword));
        }
    }
}
