package controller;

import java.util.List;

import model.Cinema;
import model.Film;
import model.FilmImpl;
import model.Room;

/**
 * Implementation for FilmController.
 */
public class FilmControllerImpl implements FilmController {

    @Override
    public List<Film> addFilmList(final Cinema cinema) {
        return cinema.getFilmList();
    }

    @Override
    public List<Room> addRoomList(final Cinema cinema) {
        return cinema.getRoomList();
    }

    @Override
    public void setFilmInRoom(final Room room, final Film film) {

    }

    @Override
    public void buyNewFilm(final Cinema cinema, final String name, final int length, 
            final String genre, final boolean over14, final boolean threeDim, final int cost) {
        Film newFilm = new FilmImpl(name, length, genre, over14, threeDim, cost);
    }

}
