package controller;

import java.util.List;

import model.Room;

/**
 * It is the interface used to set the screenings.
 *
 */
public interface ScreeningController {

    /**
     * 
     * @param roomList the room list of the cinema.
     * @return the list of screenings for all the rooms of the cinema.
     */
    List<Integer> getScreeningList(List<Room> roomList);
}
