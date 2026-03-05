package model;

public class Vak extends LesEenheid {
    private double cijfer;

    public Vak(double cijfer, String naam, int ects, int studiejaar) {
        super(naam, ects, studiejaar);
    }

    public Vak(String naam, int ects, int studiejaar) {
        this(DEFAULT_CIJFER, naam, ects, studiejaar);
    }

    @Override
    public boolean isAfgerond() {
        return false;
    }

    @Override
    public String toString() {
        return "";
    }

    public void setCijfer(double cijfer) {
    }
}
