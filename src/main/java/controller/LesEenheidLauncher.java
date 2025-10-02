package controller;

import model.LesEenheid;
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
    }
}
