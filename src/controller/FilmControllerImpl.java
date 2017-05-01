package controller;

import java.util.ArrayList;
import java.util.List;

import model.Cinema;
import model.Film;
import model.FilmImpl;
import model.Room;
import utilities.CreateCinema;

/**
 * Implementation for FilmController.
 */
public class FilmControllerImpl implements FilmController {

    @Override
    public List<Film> addFilmList() {
        return CreateCinema.getCinema().getFilmList();
    }

    @Override
    public List<Room> addRoomList() {
        return CreateCinema.getCinema().getRoomList();
    }

    @Override
    public void buyNewFilm(final int roomNumber, final String name, final int length, 
            final String genre, final boolean over14, final boolean threeDim, final int cost) 
                    throws NewFilmException {
        Film newFilm = new FilmImpl(name, length, genre, over14, threeDim, cost);
        CreateCinema.getCinema().getFilmList().forEach(film -> {
            if (film.equals(newFilm)) {
                throw new NewFilmException();
            }
        });
        CreateCinema.getCinema().buyFilm(newFilm);
        this.setFilmInRoom(roomNumber, newFilm.getName());
    }

    @Override
    public void setFilmInRoom(final int roomNumber, final String title) {
        if (!this.addFilmList().get(roomNumber).is3DAllowed() && film.is3D()) {
            Film film2 = new FilmImpl(film.getName(), film.getLenght(),
                    film.getGenre(), film.isOver14(), !film.is3D(), film.getCost());
            this.addFilmList().get(roomNumber).setFilm(film2);
        }
        this.addFilmList().get(roomNumber).setFilm(film);
    }

    @Override
    public List<String> returnTitles() {
        List<String> titlesList = new ArrayList<>();
        CreateCinema.getCinema().getFilmList().stream()
                                              .map(film -> film.getName())
                                              .forEach(s -> titlesList.add(s));
        return titlesList;
    }
}
