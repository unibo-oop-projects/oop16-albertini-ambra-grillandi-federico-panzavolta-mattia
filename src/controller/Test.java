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
        /*int filmListSize = 0;
        testFilmController(0, "Title", LENGTH, Genre.ACTION, false, false, filmListSize);
        filmListSize++;
        testFilmController(2, "Name", LENGTH - 10, Genre.FANTASY, false, true, filmListSize);
        filmListSize++;
        testFilmController(1, "Film", LENGTH, Genre.HORROR, true, false, filmListSize);
        filmListSize++;
        // Testing DiscountController and BookingController.
        testDiscountController(1, 0, 0, true);
        testBookingController("Title", 0);
        testDiscountController(2, 1, 0, true);
        testBookingController("Name", 1);*/
        // Testing SetUser.
        testSetUser();
    }

    /**
     * Test of BookingController.
     * @param title the title of the movie they want to see.
     * @param filmPos the position of the film in the film list.
     */
   /* @org.junit.Test
    public void testBookingController(final String title, final int filmPos) {
        int pos = cont.searchRoom("Title");
        assertEquals(pos, testCinema.getRoomList().indexOf(testCinema.getFilmList().get(filmPos)));
        // Testing getBookedRoom() of BookingController.
        assertEquals(cont.getBookingC().getBookedRoom(), testCinema.getRoomList().get(0));
    }

    /**
     * Test of CinemaBalance.
     */
    /*@org.junit.Test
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
     * Test of DiscountController.
     * @param nTickets the number of tickets they want to book
     * @param nUnder14 the number of people that are less than 14 years old
     * @param nStudents the number of students that want to go to the cinema
     * @param bool the condition for the test: if we want to test a right discount it is true.
     */
 /*   @org.junit.Test
    public void testDiscountController(final int nTickets, final int nUnder14, final int nStudents, final boolean bool) {
        //Testing checkDiscount().
        assertEquals(cont.checkDiscount(nTickets, nUnder14, nStudents), bool);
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
 /*   @org.junit.Test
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
 /*   @org.junit.Test
    public void testScreeningController() {

    }
*/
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
