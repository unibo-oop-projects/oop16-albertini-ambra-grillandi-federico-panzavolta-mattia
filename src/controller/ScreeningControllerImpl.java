package controller;

import java.util.ArrayList;
import java.util.List;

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

}
