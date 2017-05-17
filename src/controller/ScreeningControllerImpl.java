package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import model.Room;
import utilities.CreateCinema;

/**
 * It implements ScreeningController.
 *
 */
public class ScreeningControllerImpl implements ScreeningController {

    private List<List<Map<Character, List<Boolean>>>> seatsPosition;
    /**
     * The number of empty seats for each screening.
     */
    private List<List<Integer>> nSeats;

    /**
     * This is the constructor of the class ScreeningImpl.
     */
    public ScreeningControllerImpl() {
        this.seatsPosition = new ArrayList<>();
        this.nSeats = new ArrayList<>();
    }

    @Override
    public List<Integer> getScreeningList() {
        List<Room> roomList = CreateCinema.getCinema().getRoomList();
        List<Integer> screeningList = new ArrayList<>();
        roomList.forEach(room -> {
            screeningList.add(room.getScreening());
        });
        return screeningList;
    }

    @Override
    public void setSeatsPosition(final Map<Character, List<Boolean>> map, final int screening, final int room) {
        this.seatsPosition.get(room).set(screening, map);
        CreateCinema.getCinema().getRoomList().get(room).setLayoutRoom(map);
        /* Nel caso serva per un altro metodo
        List<Room> roomList = CreateCinema.getCinema().getRoomList();
        List<Map<String, List<Boolean>>> screenings = new ArrayList<>();
        roomList.forEach(room -> {
            for (int i = 0; i < room.getScreening(); i++) {
                screenings.add(getSeatsMap(room));
            }
            this.seatsPosition.add(screenings);
        });*/
    }

    @Override 
    public List<List<Map<Character, List<Boolean>>>> getSeatsPosition() {
        return this.seatsPosition;
    }

    @Override
    public Map<Character, List<Boolean>> selectScreening(final int room, final int screening, 
            final int nTickets) throws ScreeningException {
        Map<Character, List<Boolean>> map = this.seatsPosition.get(room).get(screening + 1);
        if (nSeats.get(room).get(screening + 1) < nTickets) {
            throw new ScreeningException();
        }
        return map;
    }

    @Override
    public boolean bookingSeat(final boolean seat) throws BookingException {
        if (!seat) {
            throw new BookingException();
        } else {
            return false;
        }
    }

    @Override
    public void setNSeats() {
        List<Integer> seats = new ArrayList<>();
        this.seatsPosition.forEach(room -> {
            room.forEach(screening -> {
                seats.add(emptySeats(screening));
            });
            this.nSeats.add(seats);
        });
    }

    @Override
    public List<List<Integer>> getNSeats() {
        return this.nSeats;
    }

    @Override
    public List<Map<Character, List<Boolean>>> getScreeningListForRoom(final int pos) {
        return this.seatsPosition.get(pos);
    }

    private int emptySeats(final Map<Character, List<Boolean>> screening) {
        int num = 0;
        for (Map.Entry<Character, List<Boolean>> entry : screening.entrySet()) {
            num += entry.getValue().stream().filter(seat -> seat).count();
        }
        return num;
    }
}
