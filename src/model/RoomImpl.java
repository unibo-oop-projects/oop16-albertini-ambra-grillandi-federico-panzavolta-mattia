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
        this.seatsLeft = seats;
        this.seatsStatus = false;
        this.roomName = roomName;
        this.seatsDispositionMap = new HashMap<>();
        if (this.seats <= FIRST_LIMIT_OF_SEATS) {
            this.rows = this.seats / FIRST_DIVISOR;
            this.seatsForRow = FIRST_DIVISOR;
        } else {
            if (this.seats > FIRST_LIMIT_OF_SEATS && this.seats <= SECOND_LIMIT_OF_SEATS) {
                this.rows = this.seats / SECOND_DIVISOR;
                this.seatsForRow = SECOND_DIVISOR;
            } else {
                if (this.seats > SECOND_LIMIT_OF_SEATS && this.seats < THIRD_LIMIT_OF_SEATS) {
                    this.rows = this.seats / THIRD_DIVISOR;
                    this.seatsForRow = THIRD_DIVISOR;
                } else {
                    this.rows = this.seats / FOURTH_DIVISOR;
                    this.seatsForRow = FOURTH_DIVISOR;
                }
            }
        }
        final List<Boolean> listOfSeatsForRow = new ArrayList<>();
        for (int i = 0; i < this.seatsForRow; i++) {
            listOfSeatsForRow.add(true);
        }
        for (int i = 0; i < this.rows; i++) {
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
        }
    }

    @Override
    public int setScreening(final int filmLength) {
        if (this.nScreenings != 0) {
            final String msg = "You have just setted the number of times this film is screened";
            throw new IllegalArgumentException(msg);
        }
        if (filmLength < FILM_LENGTH_150) {
            this.nScreenings = THREE_PROJECTIONS;
        } else {
            if (filmLength > FILM_LENGTH_150 && filmLength < FILM_LENGTH_300) {
                this.nScreenings = TWO_PROJECTIONS;
            } else {
                  this.nScreenings = ONE_PROJECTION;
              }
        }
        return this.nScreenings;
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
        for (int i = 0; i < this.seatsForRow; i++) {
            listOfSeatsForRow.add(true);
        }
        for (final Map.Entry<Character, List<Boolean>> entry : this.seatsDispositionMap.entrySet()) {
            entry.setValue(listOfSeatsForRow);
        }
    }

    @Override
    public String getRoomName() {
        return this.roomName;
    }

    //Methods used during the booking of the tickets
    @Override
    public void setSeatsLeftToBook(final int nTickets) {
        if (this.seatsLeft == 0) {
            this.seatsLeft = getSeats();
        }
        this.seatsLeft -= nTickets;
    }

    @Override
    public int getSeatsLeftToBook() {
        return this.seatsLeft;
    }

    @Override
    public void setSeatsStatus(final boolean status) {
        this.seatsStatus = status;
    }

    @Override
    public boolean isFull() {
        return this.seatsStatus;
    }
}
