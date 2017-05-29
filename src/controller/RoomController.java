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

/**
 *
 * It is the static class used to work with the room of the cinema.
 */
public final class RoomController {

    private static final String ROOM_STR = "ROOM: ";
    private static final String SEATS_STR = "N .SEATS: ";
    private static final String FILM_STR = "FILM";
    private static final String ERROR = "You can't add a film in a room that has "
            + "already a film screened if there are empty rooms";

    private RoomController() {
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
        CreateCinema.getCinema().setFilm(film, RoomController.addRoomList().get(roomNumber));
        saveRoom();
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
