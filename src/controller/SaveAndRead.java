package controller;

/**
 * It is the interface used to save and read informations on files.
 *
 * @param <X>
 *            the generic type of elements to read.
 */
public interface SaveAndRead<X> {
    /**
     * It saves informations in the file "fileName".
     *
     * @param fileName
     *            the name of the file in which it has to save informations.
     */
    void save(String fileName);

    /**
     * It read informations from the file.
     *
     * @param fileName
     *            the name of the file.
     * @return a list of X, used to return the informations read to the program.
     */
    X read(String fileName);

}
