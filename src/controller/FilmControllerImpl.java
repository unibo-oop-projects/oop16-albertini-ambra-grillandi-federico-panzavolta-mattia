package controller;

import java.util.List;

import model.Cinema;
import model.Film;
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
    public void buyNewFilm(final Cinema cinema) {
        // TODO Auto-generated method stub
    }

}
