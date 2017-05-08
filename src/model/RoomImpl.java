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

    private static final int FIRST_DIVISOR = 10;
    private static final int SECOND_DIVISOR = 15;
    private static final int THIRD_DIVISOR = 20;
    private static final int FOURTH_DIVISOR = 25;
    private static final int MIN_SEATS = 100;
    private static final int MAX_SEATS = 400;
    private static final int FILM_LENGHT_FOR_SCREENING = 150;

    private String roomName;
    private final int seats;
    private int nScreenings;
    private int rows;
    private int seatsForRow;
    private int seatsLastRow;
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
        if (this.seats <= 150) {
            if (this.seats % FIRST_DIVISOR == 0) {
                 rows = this.seats / FIRST_DIVISOR;
            }
            else {
                rows = this.seats / FIRST_DIVISOR + 1;
                seatsLastRow = this.seats % FIRST_DIVISOR;
            }
            seatsForRow = FIRST_DIVISOR;
        }
        else {
            if (this.seats > 150 && this.seats <= 250) {
                if (this.seats % SECOND_DIVISOR == 0) {
                    rows = this.seats / SECOND_DIVISOR;
                }
                else {
                    rows = this.seats / SECOND_DIVISOR + 1;
                    seatsLastRow = this.seats % SECOND_DIVISOR;
                }
                seatsForRow = SECOND_DIVISOR;
            }
            else {
                if (this.seats > 250 && this.seats < 350) {
                    if (this.seats % THIRD_DIVISOR == 0) {
                        rows = this.seats / THIRD_DIVISOR;
                    }
                    else {
                        rows = this.seats / THIRD_DIVISOR + 1;
                        seatsLastRow = this.seats % THIRD_DIVISOR;
                    }
                    seatsForRow = THIRD_DIVISOR;
                }
                else {
                   if (this.seats % FOURTH_DIVISOR == 0) {
                        rows = this.seats / FOURTH_DIVISOR;
                    }
                    else {
                        rows = this.seats / FOURTH_DIVISOR + 1;
                        seatsLastRow = this.seats % FOURTH_DIVISOR;
                    }
                    seatsForRow = FOURTH_DIVISOR;
                }
            }
        }
        List<String> rowsNames = new ArrayList<>();
        for (int i = 0 ; i < rows ; i++) {
        	rowsNames.add
        }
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
