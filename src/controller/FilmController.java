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
import model.Room;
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
    private static final String ROOM_STR = "ROOM: ";
    private static final String SEATS_STR = "N .SEATS: ";
    private static final String ERROR = "You can't add a film in a room that has "
            + "already a film screened if there are empty rooms";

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
     * It is used to show the room list.
     *
     * @return the list of room in the cinema.
     */
    public static List<Room> addRoomList() {
        if (CreateCinema.getCinema().getRoomList().stream()
                .allMatch(r -> CreateCinema.getCinema().getFilmScreened(r) == null)) {
            final List<String> list = readRoom();
            if (!list.isEmpty()) {
                list.forEach(f -> {
                    if (!f.equals(" ")) {
                        try {
                            CreateCinema.getCinema().setFilm(findFilm(f),
                                    CreateCinema.getCinema().getRoomList().get(list.indexOf(f)));
                        } catch (final TitleException e) {

                        }
                    }
                });
            }
        }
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
        final boolean check;
        // It checks if there is a film screened in that room. If there is it,
        // it checks if the other rooms in the cinema have a film screened.
        // If they haven't it throws an exception because setting a new film in a room
        // already full is impossible if there are other empty rooms.
        if (CreateCinema.getCinema().getFilmScreened(CreateCinema.getCinema().getRoomList().get(roomNumber)) != null) {
            check = CreateCinema.getCinema().getRoomList().stream()
                    .anyMatch(r -> CreateCinema.getCinema().getFilmScreened(r).equals(null));
            if (check) {
                throw new IllegalStateException(ERROR);
            }
        }
        CreateCinema.getCinema().setFilm(film, addRoomList().get(roomNumber));
        saveRoom();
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

    /**
     * It is used to saver rooms in the film.
     */
    private static void saveRoom() {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(CreateCinema.FILE_R))) {
            // It will write how much rooms there are in this cinema, then it will write
            // the number of seats for each room and the film screened in it.
            w.write("N. ROOMS: " + String.valueOf(CreateCinema.getCinema().getRoomList().size()));
            w.newLine();
            CreateCinema.getCinema().getRoomList().forEach(r -> {
                try {
                    w.write(ROOM_STR + CreateCinema.getCinema().getRoomName(r));
                    w.newLine();
                    w.write(SEATS_STR + String.valueOf(CreateCinema.getCinema().getSeats(r)));
                    w.newLine();
                    w.write(FILM_STR + " :");
                    if (CreateCinema.getCinema().getFilmScreened(r) != null) {
                        w.write(CreateCinema.getCinema().getName(CreateCinema.getCinema().getFilmScreened(r)));
                    }
                    w.newLine();
                } catch (final IOException e) {
                    System.err.println(e.getMessage());
                }
            });
        } catch (final IOException e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * It is used to read rooms from the file.
     *
     * @return the room list.
     */
    private static List<String> readRoom() {
        final List<Room> roomList = new ArrayList<>();
        final List<String> nameList = new ArrayList<>();
        final List<Integer> seatsList = new ArrayList<>();
        final List<String> filmList = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(CreateCinema.FILE_R))) {
            r.lines().forEach(l -> {
                if (l.contains(ROOM_STR)) {
                    nameList.add(l.substring(ROOM_STR.length()));
                }
                if (l.contains(SEATS_STR)) {
                    seatsList.add(Integer.parseInt(l.substring(SEATS_STR.length())));
                }
                if (l.contains(FILM_STR)) {
                    if (l.length() > (FILM_STR + " :").length()) {
                        filmList.add(l.substring((FILM_STR + " :").length()));
                    } else {
                        filmList.add(" ");
                    }
                }
            });
            for (int i = 0; i < nameList.size(); i++) {
                roomList.add(CreateCinema.getCinema().createRoom(nameList.get(i), seatsList.get(i)));
            }
            return filmList;
        } catch (final Exception e) {
            System.err.println(e.getMessage());
            return filmList;
        }
    }
}
