package controller;

import model.Room;

/**
 * It is the interface used to set the screenings.
 *
 */
public interface ScreeningController {

    /**
     * 
     * @param room of the cinema.
     * @return the number of screenings for that room.
     */
    int getScreeningInRoom(Room room);
}
