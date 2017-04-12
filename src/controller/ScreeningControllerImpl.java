package controller;

import model.Room;

/**
 * It implements ScreeningController.
 *
 */
public class ScreeningControllerImpl implements ScreeningController {

    @Override
    public int getScreeningInRoom(final Room room) {
        return room.getScreening();
    }

}
