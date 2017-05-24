package model;

import utilities.Genre;

public class TestModel {

    public void main() {
        //Test for Film
        final Film f1 = new FilmImpl("Batman", 100, Genre.ACTION, false, false);
        final Film f2 = new FilmImpl("", 242424, Genre.ANIMATION, false, true);
        final Film f3 = new FilmImpl("1j2j", 0, Genre.MYSTERY, true, false);
        final Film f4 = new FilmImpl("11223423523523523252asdadadas", 1000, Genre.ACTION, true, true);

        System.out.println("Name : " + f1.getName() + "Lenght : " + f1.getLenght() + "Genre : " + f1.getGenre()
                           + "Over 14 : " + f1.isOver14() + "Three Dimensional : " + f1.is3D());
        System.out.println("Name : " + f2.getName() + "Lenght : " + f2.getLenght() + "Genre : " + f2.getGenre()
                           + "Over 14 : " + f2.isOver14() + "Three Dimensional : " + f2.is3D());
        System.out.println("Name : " + f4.getName() + "Lenght : " + f4.getLenght() + "Genre : " + f4.getGenre()
                           + "Over 14 : " + f4.isOver14() + "Three Dimensional : " + f4.is3D());

        //Test for Room
        final Room r1 = new RoomImpl("A", 160);
        final Room r2 = new RoomImpl("A", 160);
        final Room r3 = new RoomImpl("B", 2200);
        final Room r4 = new RoomImpl("C", 364);

        r1.setFilm(f1);
        r2.setFilm(f2);
        r2.setFilm(f3);
        r4.setFilm(f4);

        System.out.println("Film screened in this room: " + r1.getFilmScreened() + "Number of screening : " + r1.getScreening());
        System.out.println("Film screened in this room: " + r2.getFilmScreened() + "Number of screening : " + r2.getScreening());
        System.out.println("Film screened in this room: " + r3.getFilmScreened() + "Number of screening : " + r3.getScreening());

        System.out.println("Number of seats: " + r1.getSeats() + "Room name : " + r1.getRoomName());

        r1.getLayoutRoom();
        r2.getLayoutRoom();

        //Test for Owner
        final Owner o1 = new OwnerImpl();

        o1.setOwnerPassword("naranarana");
        System.out.println(o1.getOwnerPassword());
        o1.setStaffPassword("");
        System.out.println(o1.getStaffPassword());

        //Test for Cinema
    }

}
