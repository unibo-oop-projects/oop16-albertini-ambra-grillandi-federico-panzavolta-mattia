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

    private static final int MIN_SEATS = 100;
    private static final int MAX_SEATS = 400;
    private static final int FILM_LENGHT_FOR_SCREENING = 150;

    private String roomName;
    private final int seats;
    private int nScreenings;
    private int rows;
    private final List<Film> filmsScreened;
    private Map<String, List<Integer>> seatsDisposition;

    public RoomImpl(final String roomName, final int seats) {
        if (seats < MIN_SEATS || seats > MAX_SEATS) {
            throw new IllegalArgumentException();
        }
        this.seats = seats;
        this.roomName = roomName;
        this.filmsScreened = new ArrayList<>();
        this.seatsDisposition = new HashMap<>();
    }


    @Override
    public List<Film> getFilm() {
        return this.filmsScreened;
    }

    @Override
    public void setFilm(final Film film) {
        this.filmsScreened.add(film);
    }

    @Override
    public void setScreening() {

    }

    @Override
    public int getScreening() {
        return this.nScreenings;
    }

    @Override
    public int getSeats() {
        return this.seats;
    }

}
