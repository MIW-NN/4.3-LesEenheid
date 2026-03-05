package model;

public class LesEenheid {
    protected static final double DEFAULT_CIJFER = -1.0;
    protected static final boolean DEFAULT_GEHAALD = false;

    private final String naam;
    private final int ects;
    private final int studiejaar;

    public LesEenheid(String naam, int ects, int studiejaar) {
    }

    public boolean isAfgerond() {
        return false;
    }

    @Override
    public String toString() {
        return "";
    }
}
