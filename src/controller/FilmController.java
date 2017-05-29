package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import model.Film;
import utilities.CreateCinema;
import utilities.Genre;

/**
 * It is the static class used to choose movies for the cinema.
 */
public final class FilmController {

    private static final String FILM_STR = "FILM";
    private static final String TITLE_STR = "TITLE: ";
    private static final String LENGTH_STR = "LENGTH: ";
    private static final String GENRE_STR = "GENRE: ";
    private static final String OVER_14_STR = "OVER 14: ";
    private static final String THREE_DIM_STR = "3D: ";

    private FilmController() {

    }

    /**
     * It is used to show the movie list.
     *
     * @return the list of the possible movies.
     */
    public static List<Film> addFilmList() {
        final List<Film> filmList = readFilm();
        // If the film list of the cinema is empty but the film list read by the file is not,
        // all the films of the list read will be added in the film list of the cinema.
        if (CreateCinema.getCinema().getFilmList().isEmpty() && !filmList.isEmpty()) {
            filmList.forEach(f -> {
                CreateCinema.getCinema().getFilmList().add(f);
            });
        }
        return CreateCinema.getCinema().getFilmList();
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
        // If the new film title is equal to a film already in the film list, it will throw a NewFilmException.
        if (CreateCinema.getCinema().getFilmList().stream().anyMatch(
                film -> CreateCinema.getCinema().getName(film).equals(CreateCinema.getCinema().getName(newFilm)))) {
            throw new NewFilmException();
        }
        // The film is not in the film list, so the owner has to buy it.
        try {
            CreateCinema.getCinema().buyFilm(newFilm);
        } catch (final IllegalArgumentException e) {
            throw e;
        }
        // Loading of the new film in the file.
        saveFilm(name, length, genre, over14, threeDim, CreateCinema.getCinema().getFilmList().size());
        // It will set the new film in the room number 'roomNumber'.
        try {
            RoomController.setFilmInRoom(roomNumber, CreateCinema.getCinema().getName(newFilm));
        } catch (final TitleException t) {
            System.err.println(t.getMessage());
        }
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
     * It resets film from the film list.
     */
    public static void resetFilm() {
        // It removes all the films from the film list and deleted what is saved in the file.
        CreateCinema.getCinema().getFilmList().removeAll(CreateCinema.getCinema().getFilmList());
        try (BufferedWriter w = new BufferedWriter(new FileWriter(CreateCinema.FILE_F))) {
            w.flush();
        } catch (final IOException e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * It is used to save films bought by the cinema in the file.
     *
     * @param filmTitle
     *            the title of the film.
     * @param length
     *            the length of the film.
     * @param genre
     *            the genre of the film.
     * @param over14
     *            if people under 14 can watch the film or not.
     * @param threeDim
     *            if the film is in 3D or not.
     * @param pos
     *            the position of the film in the film list of the cinema.
     */
    private static void saveFilm(final String filmTitle, final int length, final Genre genre, final boolean over14,
            final boolean threeDim, final int pos) {
        // It will write on the file the position of the file in the film list and a line
        // for every field of the film (one for the title, one for the length, etc.).
        final String filmStr = new String(FILM_STR + pos);
        try (BufferedWriter w = new BufferedWriter(new FileWriter(CreateCinema.FILE_F, true))) {
            w.append(filmStr + ":");
            w.newLine();
            w.write(TITLE_STR + filmTitle);
            w.newLine();
            w.write(LENGTH_STR + length);
            w.newLine();
            w.write(GENRE_STR + genre.toString());
            w.newLine();
            w.write(OVER_14_STR + over14);
            w.newLine();
            w.write(THREE_DIM_STR + threeDim);
            w.newLine();
        } catch (final IOException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * It is used to read films from the file.
     *
     * @return the list of film.
     */
    private static List<Film> readFilm() {
        final List<Film> filmList = new ArrayList<>();
        final List<String> titleList = new ArrayList<>();
        final List<Integer> lengthList = new ArrayList<>();
        final List<Genre> genreList = new ArrayList<>();
        final List<Boolean> over14List = new ArrayList<>();
        final List<Boolean> threeDimList = new ArrayList<>();
        // Creation of lists with titles, length, genre and boolean fields
        // of the films that has to be added in the film list.
        try (BufferedReader r = new BufferedReader(new FileReader(CreateCinema.FILE_F))) {
            r.lines().forEach(l -> {
                if (l.contains(TITLE_STR)) {
                    titleList.add(l.substring(TITLE_STR.length()));
                }
                if (l.contains(LENGTH_STR)) {
                    lengthList.add(Integer.parseInt(l.substring(LENGTH_STR.length())));
                }
                if (l.contains(GENRE_STR)) {
                    genreList.add(Genre.valueOf(l.substring(GENRE_STR.length())));
                }
                if (l.contains(OVER_14_STR)) {
                    over14List.add(Boolean.valueOf(l.substring(OVER_14_STR.length())));
                }
                if (l.contains(THREE_DIM_STR)) {
                    threeDimList.add(Boolean.valueOf(l.substring(THREE_DIM_STR.length())));
                }
            });
            // Creation of the films using values saved in the lists of titles, genres, etc.
            for (int i = 0; i < titleList.size(); i++) {
                filmList.add(CreateCinema.getCinema().createFilm(titleList.get(i), lengthList.get(i), genreList.get(i),
                        over14List.get(i), threeDimList.get(i)));
            }
            return filmList;
        } catch (final IOException e) {
            return filmList;
        }
    }
}
