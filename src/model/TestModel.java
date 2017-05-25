package model;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import utilities.Genre;

public class TestModel {

	@Test
    public void testmodel() {
		
		Model m = new ModelImpl(2, 1);
        //Test for Film
        final Film f1 = new FilmImpl("Avatar", 100, Genre.ACTION, false, false);
        final Film f2 = new FilmImpl("", 242424, Genre.ANIMATION, false, true);
        final Film f3 = new FilmImpl("1j2j", 0, Genre.MYSTERY, true, false);
        final Film f4 = new FilmImpl("11223423523523523252asdadadas", 1000, Genre.ACTION, true, true);
        
        assertEquals(m.getName(f1), f1.getName());
        assertEquals(m.getLength(f1), f1.getLenght());
        assertEquals(m.getGenre(f1), f1.getGenre());
        assertFalse(m.isOver14(f1));
        assertFalse(m.is3D(f1));
 

//        //Test for Room
//        final Room r1 = new RoomImpl("A", 160);
//        final Room r2 = new RoomImpl("A", 160);
//        final Room r3 = new RoomImpl("B", 2200);
//        final Room r4 = new RoomImpl("C", 364);
//
//        r1.setFilm(f1);
//        r2.setFilm(f2);
//        r2.setFilm(f3);
//        r4.setFilm(f4);
//
//        System.out.println("Film screened in this room: " + r1.getFilmScreened() + "Number of screening : " + r1.getScreening());
//        System.out.println("Film screened in this room: " + r2.getFilmScreened() + "Number of screening : " + r2.getScreening());
//        System.out.println("Film screened in this room: " + r3.getFilmScreened() + "Number of screening : " + r3.getScreening());
//
//        System.out.println("Number of seats: " + r1.getSeats() + "Room name : " + r1.getRoomName());
//
//        r1.getLayoutRoom();
//        r2.getLayoutRoom();
//
//        //Test for Owner
//        final Owner o1 = new OwnerImpl();
//
//        o1.setOwnerPassword("naranarana");
//        System.out.println(o1.getOwnerPassword());
//        o1.setStaffPassword("");
//        System.out.println(o1.getStaffPassword());

//        Test for Cinema
    }

}
