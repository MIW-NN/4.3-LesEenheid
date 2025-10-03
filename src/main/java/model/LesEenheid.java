package model;

/**
 * @author Vincent Velthuizen
 * Algemene eigenschappen van alles waar ECTS mee te verdienen is binnen een opleiding.
 */
public class LesEenheid {
    protected static final double DEFAULT_CIJFER = -1.0;
    protected static final boolean DEFAULT_GEHAALD = false;

    private static final double GRENS_VOLDOENDE = 5.5;

    private final String naam;
    private final int ects;
    private final int studiejaar;

    public LesEenheid(String naam, int ects, int studiejaar) {
        this.naam = naam;
        this.ects = ects;
        this.studiejaar = studiejaar;
    }

    public boolean isAfgerond() {
        return false;
    }

    protected static boolean isVoldoende(double cijfer) {
        return cijfer >= GRENS_VOLDOENDE;
    }

    @Override
    public String toString() {
        return String.format("%s, %d ects, studiejaar %d", this.naam, this.ects, this.studiejaar);
    }
}
