package utilities;

import model.Model;
import model.ModelImpl;

/**
 * It is the static class that creates the cinema and its owner and balance.
 *
 */
public final class CreateCinema {

    /**
     * It is the file in which passwords will be saved.
     */
    public static final String FILE = "C:\\Users\\Ambra\\Desktop\\prova.txt";

    /**
     * It is the number of rooms that the cinema will contain.
     */
    private static final int N_ROOMS = 4;
    private static final int SEATS = 150;
    private static final double TICKET_PRICE = 6.0;
    private static ModelImpl modelCinema = new ModelImpl();

    private CreateCinema() {
    }

    /**
     * @return the model of the cinema.
     */
    public static Model getCinema() {
        return modelCinema;
    }

    /**
     * It sets rooms in the cinema.
     */
    public static void setCinema() {
        final String roomName = new String("SALA");
        modelCinema.createCinema(N_ROOMS);
        modelCinema.createBalance(TICKET_PRICE);
        modelCinema.createOwner();
        for (int i = 0; i < N_ROOMS; i++) {
            modelCinema.getRoomList().add(modelCinema.createRoom(roomName + String.valueOf(i), SEATS));
        }
    }
}
