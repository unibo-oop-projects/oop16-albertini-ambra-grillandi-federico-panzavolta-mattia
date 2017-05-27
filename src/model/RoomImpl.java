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
    private static final int FIRST_LIMIT_OF_SEATS = 150;
    private static final int SECOND_LIMIT_OF_SEATS = 250;
    private static final int THIRD_LIMIT_OF_SEATS = 350;
    private static final int MIN_SEATS = 100;
    private static final int MAX_SEATS = 400;
    private static final int FILM_LENGHT_FOR_ONE_MORE_SCREENING = 150;
    private static final int THREE_PROJECTIONS = 3;
    private static final int TWO_PROJECTIONS = 2;
    private static final int CONVERSION_TO_CHAR = 65;

    private final String roomName;
    private final int seats;
    private int nScreenings;
    private int rows;
    private int seatsForRow;
    private Film filmScreenedInThisRoom;
    private Map<Character, List<Boolean>> seatsDispositionMap;
    private int seatsLeft;
    private boolean seatsStatus;

    /**
     * Builds a new {@link RoomImpl}.
     * 
     * @param roomName
     *             the name of the room
     * @param seats
     *             the number of seats in this room
     */
    public RoomImpl(final String roomName, final int seats) {
        if (seats < MIN_SEATS || seats > MAX_SEATS) {
            final String msg = "The number of seats must be between 100 and 400";
            throw new IllegalArgumentException(msg);
        }
        this.seats = seats;
        this.seatsStatus = false;
        this.roomName = roomName;
        this.seatsDispositionMap = new HashMap<>();
        if (this.seats <= FIRST_LIMIT_OF_SEATS) {
            rows = this.seats / FIRST_DIVISOR;
            seatsForRow = FIRST_DIVISOR;
        } else {
            if (this.seats > FIRST_LIMIT_OF_SEATS && this.seats <= SECOND_LIMIT_OF_SEATS) {
                rows = this.seats / SECOND_DIVISOR;
                seatsForRow = SECOND_DIVISOR;
            } else {
                if (this.seats > SECOND_LIMIT_OF_SEATS && this.seats < THIRD_LIMIT_OF_SEATS) {
                    rows = this.seats / THIRD_DIVISOR;
                    seatsForRow = THIRD_DIVISOR;
                } else {
                    rows = this.seats / FOURTH_DIVISOR;
                    seatsForRow = FOURTH_DIVISOR;
                }
            }
        }
        final List<Boolean> listOfSeatsForRow = new ArrayList<>();
        for (int i = 0; i < seatsForRow; i++) {
            listOfSeatsForRow.add(true);
        }
        for (int i = 0; i < rows; i++) {
            this.seatsDispositionMap.put((char) (i + CONVERSION_TO_CHAR), listOfSeatsForRow);
        }
    }

    @Override
    public void setLayoutRoom(final Map<Character, List<Boolean>> newMapLayout) {
        this.seatsDispositionMap =  newMapLayout;
    }

    @Override
    public Film getFilmScreened() {
        return this.filmScreenedInThisRoom;
    }

    @Override
    public void setFilm(final Film film) {
        if (this.filmScreenedInThisRoom == null) {
             this.filmScreenedInThisRoom = film;
             this.nScreenings = setScreening(film.getLength());
        } else {
             final String msg = "You can't add any more films in this romm";
             throw new IllegalArgumentException(msg);
        }
    }

    @Override
    public int setScreening(final int filmLength) {
        if (this.nScreenings != 0) {
            final String msg = "You have just setted the number of times this film is screened";
            throw new IllegalArgumentException(msg);
        }
        if (filmLength > FILM_LENGHT_FOR_ONE_MORE_SCREENING) {
            this.nScreenings = TWO_PROJECTIONS;
            return this.nScreenings;
        } else {
            this.nScreenings = THREE_PROJECTIONS;
            return this.nScreenings;
        }
    }

    @Override
    public int getScreening() {
        return this.nScreenings;
    }

    @Override
    public Map<Character, List<Boolean>> getLayoutRoom() {
        return this.seatsDispositionMap;
    }

    @Override
    public int getSeats() {
        return this.seats;
    }

    @Override
    public void reset() {
        final List<Boolean> listOfSeatsForRow = new ArrayList<>();
        for (int i = 0; i < seatsForRow; i++) {
            listOfSeatsForRow.add(true);
        }
        for (final Map.Entry<Character, List<Boolean>> entry : seatsDispositionMap.entrySet()) {
            entry.setValue(listOfSeatsForRow);
        }
    }

    @Override
    public String getRoomName() {
        return roomName;
    }
    
    public void setSeatsLeftToBook(final int nTickets) {
    	if (this.seatsLeft == 0) {
    		this.seatsLeft = getSeats();
    	}
    	this.seatsLeft -= nTickets;
    }
    
    public int getSeatsLeftToBook() {
    	return this.seatsLeft;
    }
    
    public void setSeatsStatus(final boolean status) {
    	this.seatsStatus = status;
    }
    
    public boolean isFull() {
    	return this.seatsStatus;
    }
}
