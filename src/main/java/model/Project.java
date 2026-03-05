package model;

public class Project extends LesEenheid {
    private double productCijfer;
    private double procesCijfer;
    private double techniekCijfer;

    public Project(double productCijfer, double procesCijfer, double techniekCijfer,
                   String naam, int ects, int studiejaar) {
        super(naam, ects, studiejaar);
    }

    public Project(String naam, int ects, int studiejaar) {
        this(DEFAULT_CIJFER, DEFAULT_CIJFER, DEFAULT_CIJFER, naam, ects, studiejaar);
    }

    @Override
    public boolean isAfgerond() {
        return false;
    }

    @Override
    public String toString() {
        return "";
    }

    public void setProductCijfer(double productCijfer) {
    }

    public void setProcesCijfer(double procesCijfer) {
    }

    public void setTechniekCijfer(double techniekCijfer) {
    }
}
