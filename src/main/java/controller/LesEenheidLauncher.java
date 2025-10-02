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
    }
}
