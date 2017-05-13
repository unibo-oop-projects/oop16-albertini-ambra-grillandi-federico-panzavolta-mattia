package model;

import java.util.ArrayList;
import java.util.List;
import utilities.CreateCinema;

public class CinemaImpl implements Cinema {


    private static final int MIN_ROOMS = 2;
    private static final int MAX_ROOMS = 8;
    
    private final List<Room> rooms = new ArrayList<>();
    private final List<Film> films = new ArrayList<>();
    private int nRooms;

    public CinemaImpl(int nRooms) {
        if (nRooms < MIN_ROOMS || nRooms > MAX_ROOMS) {
            throw new IllegalArgumentException();
        }
        this.nRooms = nRooms;
    }

    @Override
    public void removeFilm(final Film film) {
       this.films.remove(this.films.indexOf(film));

    }

    @Override
    public void buyFilm(final Film film, final Balance b) {
       this.films.add(film);
       b.incExpense(film);
    }

    @Override
    public void addInRoom() {

    }

    @Override
    public List<Film> getFilmList() {
        return this.films;
    }

    @Override
    public List<Room> getRoomList() {
        return this.rooms;
    }

}
