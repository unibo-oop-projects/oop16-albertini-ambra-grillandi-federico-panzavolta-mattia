package controller;

import java.util.List;
import java.util.Map;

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

    /**
     * 
     * @param roomList the room list of the cinema.
     */
    void setSeatsPosition(List<Room> roomList);

    /**
     * 
     * @return the list of the seats position in all the rooms of the cinema.
     *         The list contains the lists of seat maps because there is a map for each screening in a room.
     */
    //The list of Boolean is used to set the seat at false when it is booked.
    List<List<Map<String, List<Boolean>>>> getSeatsPosition();

    /**
     * 
     * @param room the number of the room in which they want to go.
     * @param screening they want to book.
     * @param nTickets they want to buy.
     * @return the seats map for that screening.
     * @throws ScreeningException if there aren't enough empty seats.
     */
    Map<String, List<Boolean>> selectScreening(int room, int screening, int nTickets) 
           throws ScreeningException;

    /**
     * 
     * @param seat that the user wants to book.
     * @throws BookingException if the seat is already booked.
     * @return true if the seat can be booked.
     */
    boolean bookingSeat(boolean seat) throws BookingException;

    /**
     * It counts the number of empty seats for each screening.
     */
    void setNSeats();

    /**
     * @return the number of empty seats for each screening.
     */
    List<List<Integer>> getNSeats();
}
