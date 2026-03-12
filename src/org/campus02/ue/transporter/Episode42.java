package org.campus02.ue.transporter;

public class Episode42 {

    public static void main(String[] args) {
        Starship enterprise = new Starship("enterprise");
        enterprise.beamUp("Captain Kirk", "Riga IV");

        // Simuliert Mehrfachausführungen
//        for (int i = 0; i < 10; i++) {
//
//            System.out.println("Enterprise:");
//            enterprise.beamUp("Captain Kirk", "Riga IV");
//            System.out.println();
//        }
    }
}