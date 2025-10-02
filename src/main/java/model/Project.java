package model;

/**
 * @author Vincent Velthuizen
 * Een copmlexe leseenheid waarvan de beoordeling uit 3 cijfers bestaat.
 */
public class Project extends LesEenheid {
    private double productCijfer;
    private double procesCijfer;
    private double techniekCijfer;

    public Project(double productCijfer, double procesCijfer, double techniekCijfer,
                   String naam, int ects, int studiejaar) {
        super(naam, ects, studiejaar);
        this.productCijfer = productCijfer;
        this.procesCijfer = procesCijfer;
        this.techniekCijfer = techniekCijfer;
    }

    @Override
    public String toString() {
        return String.format("%s (%.1f, %.1f, %.1f)",
                super.toString(), this.productCijfer, this.procesCijfer, this.techniekCijfer);
    }
}
