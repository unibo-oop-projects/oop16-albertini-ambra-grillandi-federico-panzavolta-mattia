package controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import model.Film;
import model.Room;
import utilities.CreateCinema;
import utilities.Genre;

/**
 * It is the static class used to choose movies for the cinema.
 */
public final class FilmController {

    private FilmController() {

    }

    /**
     * It is used to show the movie list.
     *
     * @return the list of the possible movies.
     */
    public static List<Film> addFilmList() {
        return CreateCinema.getCinema().getFilmList();
    }

    /**
     * It is used to show the room list.
     *
     * @return the list of room in the cinema.
     */
    public static List<Room> addRoomList() {
        return CreateCinema.getCinema().getRoomList();
    }

    /**
     * It is used to buy a new movie and to insert it in the movie list of the cinema.
     *
     * @param roomNumber
     *            the position of the room in the roomList.
     * @param name
     *            of the movie.
     * @param length
     *            of the movie.
     * @param genre
     *            of the movie.
     * @param over14
     *            if this movie can't be seen from people that are less than 14.
     * @param threeDim
     *            if this movie can be screening in 3D.
     * @throws NewFilmException
     *             if the movie is already in the film list.
     *
     */
    public static void buyNewFilm(final int roomNumber, final String name, final int length, final Genre genre,
            final boolean over14, final boolean threeDim) throws NewFilmException {
        final Film newFilm = CreateCinema.getCinema().createFilm(name, length, genre, over14, threeDim);
        if (CreateCinema.getCinema().getFilmList().stream()
                .anyMatch(film -> CreateCinema.getCinema().getName(film).equals(CreateCinema.getCinema()
                        .getName(CreateCinema.getCinema().createFilm(name, length, genre, over14, threeDim))))) {
            throw new NewFilmException();
        }

        CreateCinema.getCinema().buyFilm(newFilm, CreateCinema.getCinema().getBalance());
        // saveFilm(newFilm.getName());
        try {
            setFilmInRoom(roomNumber, CreateCinema.getCinema().getName(newFilm));
        } catch (final TitleException t) {
            System.err.println(t.getMessage());
        }
    }

    /**
     * It is used to set the chosen film in the chosen room.
     *
     * @param roomNumber
     *            the position of the room in the roomList.
     * @param title
     *            of the film chosen by the owner for the room.
     * @throws TitleException
     *             if the title is not the one of a film in the film list.
     */
    public static void setFilmInRoom(final int roomNumber, final String title) throws TitleException {
        final Film film = findFilm(title);
        CreateCinema.getCinema().setFilm(film, addRoomList().get(roomNumber));
    }

    /**
     * @return the list of titles of all the movies bought by the cinema.
     */
    public static List<String> returnTitles() {
        final List<Film> filmList = CreateCinema.getCinema().getFilmList();
        // It creates a list of string transforming the list of film in a list of titles.
        return new ArrayList<String>(
                Arrays.asList(filmList.stream().map(f -> CreateCinema.getCinema().getName(f)).toArray(String[]::new)));
    }

    /**
     * It finds the film that has the title passed as argument.
     *
     * @param title
     *            the title of the film researched.
     * @return the film.
     * @throws IllegalArgumentException
     *             if the film with that title is not in the film list.
     */
    private static Film findFilm(final String title) throws TitleException {
        final List<Film> film = CreateCinema.getCinema().getFilmList();
        // It searches the film with that title in the list.
        final List<Film> filmList = new ArrayList<>(Arrays.asList(
                film.stream().filter(f -> CreateCinema.getCinema().getName(f).equals(title)).toArray(Film[]::new)));
        // It throws the exception if the new size of the list is different from 1.
        if (filmList.size() != 1) {
            throw new TitleException();
        }
        return filmList.get(0);
    }

    // private static void saveFilm(final String filmTitle) {
    // try (BufferedWriter w = new BufferedWriter(new FileWriter(CreateCinema.FILE, true))) {
    // w.append(filmTitle);
    // } catch (final IOException e) {
    // System.err.println("ERROR: " + e.getMessage());
    // }
    // }
}
