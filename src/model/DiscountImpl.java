package model;

/**
 * 
 * This is an implementation of {@link model.Room}.
 * 
 */
public  class DiscountImpl implements Discount {

    private final int nStudents;
    private final int nUnder14;

    public DiscountImpl(final int nUnder14, final int nStudents) {
        this.nUnder14 = nUnder14;
        this.nStudents = nStudents;
    }

    @Override
    public int getNumberStudents() {
        return nStudents;
    }

    @Override
    public int getNumberUnder14() {
        return nUnder14;
    }

}
