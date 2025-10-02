package model;

/**
 * @author Vincent Velthuizen
 * Algemene eigenschappen van alles waar ECTS mee te verdienen is binnen een opleiding.
 */
public class LesEenheid {
    private String naam;
    private int ects;
    private int studiejaar;

    public LesEenheid(String naam, int ects, int studiejaar) {
        this.naam = naam;
        this.ects = ects;
        this.studiejaar = studiejaar;
    }

    @Override
    public String toString() {
        return String.format("%s, %d ects, studiejaar %d", this.naam, this.ects, this.studiejaar);
    }
}
