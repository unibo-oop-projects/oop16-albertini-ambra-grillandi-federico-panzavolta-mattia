package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.Test;

import utilities.Genre;

public class TestModel {

	@Test
    public void testmodel() {

		Model m = new ModelImpl(2, 100.5);
        //Test for Film
        final Film f1 = new FilmImpl("Avatar", 100, Genre.ACTION, false, false);
        final Film f2 = new FilmImpl("", 242424, Genre.ANIMATION, false, true);
        final Film f3 = new FilmImpl("1j2j", 0, Genre.MYSTERY, true, false);
        final Film f4 = new FilmImpl("11223423523523523252asdadadas", 1000, Genre.ACTION, true, true);

        assertEquals(m.getName(f1), "Avatar");
        assertEquals(m.getLength(f1), 100);
        assertEquals(m.getGenre(f1), Genre.ACTION);
        assertFalse(m.isOver14(f1));
        assertFalse(m.is3D(f1));
 

        //Test for Room
        final Room r1 = new RoomImpl("A", 160);
        final Room r2 = new RoomImpl("A", 160);
        final Room r3 = new RoomImpl("B", 2200);
        final Room r4 = new RoomImpl("C", 364);

        m.setFilm(f1, r1);
        m.setFilm(f2, r1);
        assertEquals(m.getFilmScreened(r1), f1);
        assertEquals(m.getRoomName(r1), "A");
        assertEquals(m.getScreening(r2), 2);

        //Test for Owner
        m.setOwnerPassword("lol");
        m.setStaffPassword("rqrq");

        assertEquals(m.getOwnerPassword(), "lol");
        assertEquals(m.getStaffPassword(), "rqrq");
        
        //Test for Balance
        
        m.buyFilm(f1);
        m.buyFilm(f3);
        assertEquals(m.getBudget(), 9800, 0.0);
        
        m.addRoom(r3);
        m.addRoom(r4);
        m.getRoomList();
        
        m.removeFilm(f1);
        assertEquals()
        m.removeFilm(f2);
        
        
        //Test for Booking

    }

}
