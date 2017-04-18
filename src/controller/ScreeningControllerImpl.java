package controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Room;

/**
 * It implements ScreeningController.
 *
 */
public class ScreeningControllerImpl implements ScreeningController {

    private List<List<Map<String, List<Boolean>>>> seatsPosition;
    /**
     * The number of empty seats for each screening.
     */
    private List<List<Integer>> nSeats;

    @Override
    public List<Integer> getScreeningList(final List<Room> roomList) {
        List<Integer> screeningList = new ArrayList<>();
        roomList.forEach(room -> {
            screeningList.add(room.getScreening());
        });
        return screeningList;
    }

    @Override
    public void setSeatsPosition(final List<Room> roomList) {
        List<Integer> copy = this.getScreeningList(roomList);
        this.seatsPosition = new ArrayList<>();
        List<Map<String, List<Boolean>>> screenings = new ArrayList<>();
        int j;
        copy.forEach(room -> {
            for (int i = 0; i < room; i++) {
                screenings.add(roomList.get(j).getSeatsMap());
            }
            this.seatsPosition.add(screenings);
            j++;
        });
    }

    @Override 
    public List<List<Map<String, List<Boolean>>>> getSeatsPosition() {
        return this.seatsPosition;
    }

    @Override
    public Map<String, List<Boolean>> selectScreening(final int room, final int screening, 
            final int nTickets) throws ScreeningException {
        Map<String, List<Boolean>> map = this.seatsPosition.get(room).get(screening + 1);
        if (nSeats.get(room).get(screening + 1) < nTickets) {
            throw new ScreeningException();
        } else {
            return map;
        }
    }

    @Override
    public void bookingSeat(final boolean seat) throws BookingException {
        if (!seat) {
            throw new BookingException();
        } else {
            seat = false;
        }
    }

    @Override
    public void setNSeats() {
        List<Integer> seats = new ArrayList<>();
        int num;
        this.seatsPosition.forEach(room -> {
            room.forEach(screening -> {
                for (final Map.Entry<String, List<Boolean>> entry : screening.entrySet()) {
                    entry.getValue().forEach(seat -> {
                        if (seat) {
                            num++;
                        }
                    });
                }
                seats.add(num);
                num = 0;
            });
            this.nSeats.add(seats);
        });
    }

    @Override
    public List<List<Integer>> getNSeats() {
        return this.nSeats;
    }
}
