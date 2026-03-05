package model;

public class ProfessionalSkill extends LesEenheid {
    private boolean gehaald;

    public ProfessionalSkill(boolean gehaald, String naam, int ects, int studiejaar) {
        super(naam, ects, studiejaar);
    }

    public ProfessionalSkill(String naam, int ects, int studiejaar) {
        this(DEFAULT_GEHAALD, naam, ects, studiejaar);
    }

    @Override
    public boolean isAfgerond() {
        return false;
    }

    @Override
    public String toString() {
        return "";
    }

    public void setGehaald(boolean gehaald) {
    }
}
