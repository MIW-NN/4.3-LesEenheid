package model;

/**
 * @author Vincent Velthuizen
 * Een leseenheid die wel of niet gehaald kan worden (pass/fail)
 */
public class ProfessionalSkill extends LesEenheid {
    private boolean gehaald;

    public ProfessionalSkill(boolean gehaald, String naam, int ects, int studiejaar) {
        super(naam, ects, studiejaar);
        this.gehaald = gehaald;
    }

    public ProfessionalSkill(String naam, int ects, int studiejaar) {
        this(DEFAULT_GEHAALD, naam, ects, studiejaar);
    }

    @Override
    public boolean isAfgerond() {
        return gehaald;
    }

    @Override
    public String toString() {
        return String.format("%s, %s gehaald",
                super.toString(),
                this.gehaald ? "wel" : "niet");
    }

    public void setGehaald(boolean gehaald) {
        this.gehaald = gehaald;
    }
}
