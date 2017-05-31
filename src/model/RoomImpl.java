package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * This is an implementation of {@link model.Room}.
 *
 */
public class RoomImpl implements Room {

    private static final int DIVIDE_FOR_10 = 10;
    private static final int DIVIDE_FOR_15 = 15;
    private static final int DIVIDE_FOR_20 = 20;
    private static final int DIVIDE_FOR_25 = 25;
    private static final int FIRST_LIMIT_OF_SEATS = 150;
    private static final int SECOND_LIMIT_OF_SEATS = 250;
    private static final int THIRD_LIMIT_OF_SEATS = 350;
    private static final int MIN_SEATS = 100;
    private static final int MAX_SEATS = 400;
    private static final int FILM_LENGTH_150 = 150;
    private static final int FILM_LENGTH_300 = 300;
    private static final int THREE_PROJECTIONS = 3;
    private static final int TWO_PROJECTIONS = 2;
    private static final int ONE_PROJECTION = 1;
    private static final int CONVERSION_TO_CHAR = 65;

    private final String roomName;
    private final int seats;
    private int nScreenings;
    private int rows;
    private int seatsForRow;
    private Film filmScreenedInThisRoom;
    private Map<Character, List<Boolean>> seatsDispositionMap;
    private List<Map<Character, List<Boolean>>> listMapScreening;

    /**
     * Builds a new {@link RoomImpl}.
     *
     * @param roomName
     *            the name of the room
     * @param seats
     *            the number of seats in this room
     */
    public RoomImpl(final String roomName, final int seats) {
        if (seats < MIN_SEATS || seats > MAX_SEATS) {
            final String msg = "The number of seats must be between 100 and 400";
            throw new IllegalArgumentException(msg);
        }
        this.seats = seats;
        this.roomName = roomName;
        seatsDispositionMap = new HashMap<>();
        if (this.seats <= FIRST_LIMIT_OF_SEATS) {
            rows = this.seats / DIVIDE_FOR_10;
            seatsForRow = DIVIDE_FOR_10;
        } else {
            if (this.seats > FIRST_LIMIT_OF_SEATS && this.seats <= SECOND_LIMIT_OF_SEATS) {
                rows = this.seats / DIVIDE_FOR_15;
                seatsForRow = DIVIDE_FOR_15;
            } else {
                if (this.seats > SECOND_LIMIT_OF_SEATS && this.seats < THIRD_LIMIT_OF_SEATS) {
                    rows = this.seats / DIVIDE_FOR_20;
                    seatsForRow = DIVIDE_FOR_20;
                } else {
                    rows = this.seats / DIVIDE_FOR_25;
                    seatsForRow = DIVIDE_FOR_25;
                }
            }
        }
        for (int i = 0; i < rows; i++) {
            final List<Boolean> listOfSeatsForRow = new ArrayList<>();
            for (int j = 0; j < seatsForRow; j++) {
                listOfSeatsForRow.add(true);
            }
            seatsDispositionMap.put((char) (i + CONVERSION_TO_CHAR), listOfSeatsForRow);
        }
    }

    @Override
    public void setLayoutRoom(final Map<Character, List<Boolean>> newMapLayout) {
        seatsDispositionMap = newMapLayout;
    }

    @Override
    public Film getFilmScreened() {
        return filmScreenedInThisRoom;
    }

    @Override
    public void setFilm(final Film film) {
        filmScreenedInThisRoom = film;
        nScreenings = setScreening(film.getLength());
    }

    @Override
    public int setScreening(final int filmLength) {
        if (filmLength < FILM_LENGTH_150) {
            nScreenings = THREE_PROJECTIONS;
        } else {
            if (filmLength > FILM_LENGTH_150 && filmLength < FILM_LENGTH_300) {
                nScreenings = TWO_PROJECTIONS;
            } else {
                nScreenings = ONE_PROJECTION;
            }
        }
        setListMapScreening();
        return nScreenings;
    }

    @Override
    public int getScreening() {
        return nScreenings;
    }

    @Override
    public Map<Character, List<Boolean>> getLayoutRoom() {
        return seatsDispositionMap;
    }

    @Override
    public int getSeats() {
        return seats;
    }

    @Override
    public void reset() {
        final List<Boolean> listOfSeatsForRow = new ArrayList<>();
        for (int i = 0; i < seatsForRow; i++) {
            listOfSeatsForRow.add(true);
        }
        seatsDispositionMap.forEach((k, v) -> seatsDispositionMap.replace(k, v, listOfSeatsForRow));
    }

    @Override
    public String getRoomName() {
        return roomName;
    }

    @Override
    public void changeListMapScreening(final List<Map<Character, List<Boolean>>> maps) {
        listMapScreening = maps;
    }

    @Override
    public List<Map<Character, List<Boolean>>> getListMapScreening() {
        return listMapScreening;
    }

    public void setListMapScreening() {
        listMapScreening = new ArrayList<>();
        for (int i = 0; i < nScreenings; i++) {
        	final Map<Character, List<Boolean>> map = this.seatsDispositionMap;
            listMapScreening.add(map);
        }
    }
}
