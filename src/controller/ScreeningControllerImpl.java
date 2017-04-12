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

    @Override
    public List<Integer> getScreeningList(final List<Room> roomList) {
        List<Integer> screeningList = new ArrayList<>();
        roomList.forEach(room -> {
            screeningList.add(room.getScreening());
        });
        return screeningList;
    }

    @Override
    public List<List<Map<String, List<Boolean>>>> getSeatsPosition(final List<Room> roomList) {
        List<Integer> copy = this.getScreeningList(roomList);
        List<List<Map<String, List<Boolean>>>> seatsPositionList = new ArrayList<>();
        List<Map<String, List<Boolean>>> screenings = new ArrayList<>();
        int j;
        copy.forEach(room -> {
            for (int i = 0; i < room; i++) {
                screenings.add(roomList.get(j).getSeatsMap());
            }
            seatsPositionList.add(screenings);
            j++;
        });
        return seatsPositionList;
    }

    @Override
    public void bookingSeat(final boolean seat) throws BookingException {
        if (!seat) {
            throw new BookingException();
        } else {
            seat = false;
        }
    }
}
