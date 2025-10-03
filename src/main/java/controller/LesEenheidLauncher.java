package controller;

import model.LesEenheid;
import model.ProfessionalSkill;
import model.Project;
import model.Vak;

/**
 * @author Vincent Velthuizen
 * Testen van leseenheden
 */
public class LesEenheidLauncher {

    public static void main(String[] args) {
        LesEenheid lesEenheid = new LesEenheid("Algemeen", 3, 2);
        System.out.println(lesEenheid);

        Vak vak = new Vak(7.8, "OOP1", 3, 1);
        System.out.println(vak);

        ProfessionalSkill professionalSkill = new ProfessionalSkill(
                false,
                "Personal Skills",
                2,
                1);
        System.out.println(professionalSkill);

        professionalSkill.setGehaald(true);
        System.out.println(professionalSkill);

        Project project = new Project(7.4, 6.8, 8.0, "Fasten Your Seatbelts", 12, 1);
        System.out.println(project);

        Vak db = new Vak("Databases", 3, 1);
        System.out.println(db + ", afgerond: " + db.isAfgerond());
        db.setCijfer(5.499999);
        System.out.println(db + ", afgerond: " + db.isAfgerond());
        db.setCijfer(5.5);
        System.out.println(db + ", afgerond: " + db.isAfgerond());
        ProfessionalSkill ictEthics = new ProfessionalSkill("ICT Ethics", 2, 2 );
        System.out.println(ictEthics + ", afgerond: " + ictEthics.isAfgerond());
        ictEthics.setGehaald(true);
        System.out.println(ictEthics + ", afgerond: " + ictEthics.isAfgerond());
        Project agile = new Project("Agile Development", 12, 1);
        System.out.println(agile + ", afgerond: " + agile.isAfgerond());
        agile.setTechniekCijfer(5.499999);
        agile.setProcesCijfer(5.5);
        agile.setProductCijfer(5.5);
        System.out.println(agile + ", afgerond: " + agile.isAfgerond());
        agile.setTechniekCijfer(5.5);
        agile.setProcesCijfer(5.4999999);
        System.out.println(agile + ", afgerond: " + agile.isAfgerond());
        agile.setProcesCijfer(10);
        agile.setProductCijfer(5.499999);
        System.out.println(agile + ", afgerond: " + agile.isAfgerond());
        agile.setProductCijfer(10);
        System.out.println(agile + ", afgerond: " + agile.isAfgerond());
        agile.setTechniekCijfer(10);
        System.out.println(agile + ", afgerond: " + agile.isAfgerond());
    }
}
