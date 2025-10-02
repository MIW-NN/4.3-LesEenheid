package controller;

import model.LesEenheid;

/**
 * @author Vincent Velthuizen
 * Testen van leseenheden
 */
public class LesEenheidLauncher {

    public static void main(String[] args) {
        LesEenheid lesEenheid = new LesEenheid("Algemeen", 3, 2);
        System.out.println(lesEenheid);
    }
}
