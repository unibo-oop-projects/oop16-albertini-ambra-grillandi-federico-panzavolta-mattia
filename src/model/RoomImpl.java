package model;

/**
 * 
 * This is an implementation of {@link model.Room}.
 * 
 */
public class RoomImpl implements Room {

    private static final int MIN_SEATS = 100;
    private static final int MAX_SEATS = 400;
    private static final int FILM_LENGHT_FOR_SCREENING = 150;

    private final int seats;
    private final int nScreenings;
    private int rows;
    
    public RoomImpl(final int seats) {
    	if (seats > MIN_SEATS && seats < MAX_SEATS) {
    		
    	}
    	
    	
    }


    @Override
    public Film getFilm() {
		return null;
    }

    @Override
    public void setFilm() {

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
