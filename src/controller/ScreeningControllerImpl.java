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

    private final List<List<Map<Character, List<Boolean>>>> seatsPosition;
    // /**
    // * The number of empty seats for each screening.
    // */
    // private final List<List<Integer>> nSeats;

    /**
     * This is the constructor of the class ScreeningImpl.
     */
    public ScreeningControllerImpl() {
        seatsPosition = new ArrayList<>();
        // nSeats = new ArrayList<>();
        setRooms();
    }

    @Override
    public List<Integer> getScreeningList() {
        final List<Integer> screeningList = new ArrayList<>();
        CreateCinema.getCinema().getRoomList().forEach(room -> {
            screeningList.add(room.getScreening());
        });
        return screeningList;
    }

    @Override
    public void setSeatsPosition(final Map<Character, List<Boolean>> map, final int screening, final int room) {
        seatsPosition.get(room).set(screening, map);
        // CreateCinema.getCinema().setLayoutRoom(map, CreateCinema.getCinema().getRoomList().get(room));

    }

    // @Override
    // public List<List<Map<Character, List<Boolean>>>> getSeatsPosition() {
    // return seatsPosition;
    // }

    // @Override
    // public Map<Character, List<Boolean>> selectScreening(final int room, final int screening, final int nTickets)
    // throws ScreeningException {
    // final Map<Character, List<Boolean>> map = seatsPosition.get(room).get(screening + 1);
    // if (nSeats.get(room).get(screening + 1) < nTickets) {
    // throw new ScreeningException();
    // }
    // return map;
    // }

    // @Override
    // public boolean bookingSeat(final boolean seat) throws BookingException {
    // if (!seat) {
    // throw new BookingException();
    // } else {
    // return false;
    // }
    // }

    // @Override
    // public void setNSeats() {
    // final List<Integer> seats = new ArrayList<>();
    // seatsPosition.forEach(room -> {
    // room.forEach(screening -> {
    // seats.add(emptySeats(screening));
    // });
    // nSeats.add(seats);
    // });
    // }
    //
    // @Override
    // public List<List<Integer>> getNSeats() {
    // return nSeats;
    // }

    @Override
    public List<Map<Character, List<Boolean>>> getScreeningListForRoom(final int pos) {
        return seatsPosition.get(pos);
    }

    @Override
    public int emptySeats(final Map<Character, List<Boolean>> screening) {
        int num = 0;
        for (final Map.Entry<Character, List<Boolean>> entry : screening.entrySet()) {
            num += entry.getValue().stream().filter(seat -> seat).count();
        }
        return num;
    }

    private void setRooms() {
        final List<Room> roomList = CreateCinema.getCinema().getRoomList();
        final List<Map<Character, List<Boolean>>> screenings = new ArrayList<>();
        roomList.forEach(room -> {
            for (int i = 0; i < room.getScreening(); i++) {
                // screenings.add(CreateCinema.getCinema().getLayoutRoom(room));
            }
            seatsPosition.add(screenings);
        });
    }

}
