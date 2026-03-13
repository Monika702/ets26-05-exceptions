package org.campus02.nummernraten;

import java.util.Random;
import java.util.Scanner;

public class NummerRaten2 {

    public static void main(String[] args) {

        // Zahlen zwischen inkl. 0 und exkl. 10
        int randomNumber = new Random().nextInt(10);

        // initialer input = -1
        int input = -1;

        Scanner scanner = new Scanner(System.in);

        while (input != randomNumber) {
            System.out.println("Gib bitte eine Zahl ein: ");
            String userInput = scanner.next();

            // mögliche Exception (NotANumberException)
            // Exception wird gefangen und bearbeitet
            // Benutzer wird informiert, dass keine Zahl eingegeben wurde
            try {
                input = parseInput(userInput);

                if (input != randomNumber) {
                    System.out.println("Leider nein. Probiere es nochmal");
                }
            } catch (NotANumberException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Super. Zahl erraten");
    }

    private static int parseInput(String userInput) throws NotANumberException {
        try {
            return Integer.parseInt(userInput);
        } catch (NumberFormatException e) {
            // fangen der NumberFormatException
            throw new NotANumberException("Keine Nummer eingegeben", e);
        }
    }
}