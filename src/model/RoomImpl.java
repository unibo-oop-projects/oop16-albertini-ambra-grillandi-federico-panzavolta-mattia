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
    private static final int FILM_LENGHT_FOR_ONE_MORE_SCREENING = 150;
    private static final int ONE_MORE_FILM = 1;
    private static final int TWO_MORE_FILM = 2;
    
    private String roomName;
    private final int seats;
    private int nScreenings;
    private int rows;
    private int seatsForRow;
    private final List<Film> filmsScreened;
    private Map<Character, List<Integer>> seatsDispositionMap;

    public RoomImpl(final String roomName, final int seats) {
        if (seats < MIN_SEATS || seats > MAX_SEATS) {
            throw new IllegalArgumentException();
        }
        this.seats = seats;
        this.roomName = roomName;
        this.filmsScreened = new ArrayList<>();
        this.seatsDispositionMap = new HashMap<>();
        if (this.seats <= 150) {
            rows = this.seats / FIRST_DIVISOR;
            seatsForRow = FIRST_DIVISOR;
        }
        else {
            if (this.seats > 150 && this.seats <= 250) {
                rows = this.seats / SECOND_DIVISOR;
                seatsForRow = SECOND_DIVISOR;
            }
            else {
                if (this.seats > 250 && this.seats < 350) {
                    rows = this.seats / THIRD_DIVISOR;
                    seatsForRow = THIRD_DIVISOR;
                }
                else {
                    rows = this.seats / FOURTH_DIVISOR;
                    seatsForRow = FOURTH_DIVISOR;
                }
            }
        }
        final List<Integer> listOfSeatsForRow = new ArrayList<>();
        for (int i = 1; i <= seatsForRow; i++) {
        	listOfSeatsForRow.add(i);
        }
        for (int i = 0; i < rows; i++) {
        	seatsDispositionMap.put((char) (i + 65), listOfSeatsForRow);
        }
    }


    @Override
    public List<Film> getFilm() {
        return this.filmsScreened;
    }

    @Override
    public void setFilm(final Film film) {
    	if (this.filmsScreened == null) {
    		 this.filmsScreened.add(film);
    		 this.nScreenings = setScreening (film.getLenght());
    	}
    	else {
    		if (this.nScreenings == TWO_MORE_FILM) {
    			this.filmsScreened.add(film);
    			this.nScreenings--;
    		}
    		else {
    			if (this.nScreenings == ONE_MORE_FILM) {
    				this.filmsScreened.add(film);
        			this.nScreenings--;
    			}
    			else {
    				System.out.println("You can't add any more films to this room");
    			}
    		}
    	}
    }

    @Override
    public int setScreening(final int filmLength) {
		if (filmLength > FILM_LENGHT_FOR_ONE_MORE_SCREENING) {
			return this.nScreenings = ONE_MORE_FILM;
		}
		else {
			return this.nScreenings = TWO_MORE_FILM;
		}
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
