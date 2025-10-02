package model;

/**
 * @author Vincent Velthuizen
 * Een leseenheid die wordt afgerond met een tentamen (waarvoor een cijfer wordt gegeven)
 */
public class Vak extends LesEenheid {
    private double cijfer;

    public Vak(double cijfer, String naam, int ects, int studiejaar) {
        super(naam, ects, studiejaar);
        this.cijfer = cijfer;
    }

    @Override
    public String toString() {
        return String.format("%s, cijfer %s", super.toString(), this.cijfer);
    }
}
