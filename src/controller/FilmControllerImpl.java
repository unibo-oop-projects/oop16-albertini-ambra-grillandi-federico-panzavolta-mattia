package controller;

import java.util.ArrayList;
import java.util.Arrays;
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
    public void setFilmInRoom(final int roomNumber, final String title) throws TitleException {
        Film film = this.findFilm(title);
        if (!this.addRoomList().get(roomNumber).is3DAllowed() && film.is3D()) {
            Film film2 = new FilmImpl(film.getName(), film.getLenght(),
                    film.getGenre(), film.isOver14(), !film.is3D(), film.getCost());
            this.addRoomList().get(roomNumber).setFilm(film2);
        }
        this.addRoomList().get(roomNumber).setFilm(film);
    }

    @Override
    public List<String> returnTitles() {
        List<Film> filmList = CreateCinema.getCinema().getFilmList();
        //It creates a list of string transforming the list of film in a list of titles.
        return new ArrayList<String>(Arrays.asList(filmList.stream()
                                                           .map(f -> f.getName())
                                                           .toArray(String[] :: new)));
    }

    /**
     * It finds the film that has the title passed as argument.
     * @param title the title of the film researched.
     * @return the film.
     * @throws IllegalArgumentException if the film with that title is not in the film list.
     */
    private Film findFilm(final String title) throws TitleException {
        List<Film> film = CreateCinema.getCinema().getFilmList();
        //It searches the film with that title in the list.
        film.stream().filter(f -> f.getName().equals(title)).close();
        //It throws the exception if the new size of the list is different from 1.
        if (film.size() != 1) {
            throw new TitleException();
        }
        return film.get(0);
    }
}
