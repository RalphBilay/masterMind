
package basisProgameren;

import java.util.Scanner;
import java.util.Random;

public class masermindRandomizer {

    String[] kleur = {
        "blauw", "groen", "geel",
        "rood", "paars", "oranje"
    };

    // Controleren of de ingevoerde kleur bestaat
    public boolean controllerenOfWaardeInVerzamelingZit(
            String userAntwoord) {

        for (String element : kleur) {

            if (element.equalsIgnoreCase(userAntwoord)) {
                return true;
            }
        }

        return false;
    }

    // Gebruiker vier kleuren laten invoeren
    public String[] userInput(Scanner sc) {

        String[] vakken = new String[4];

        for (int teller = 0; teller < 4; teller++) {

            boolean geldig = false;

            while (!geldig) {

                System.out.print("- Pion " + (teller + 1) + " :");

                vakken[teller] = sc.next();

                if (controllerenOfWaardeInVerzamelingZit(
                        vakken[teller])) {

                    geldig = true;

                } else {

                    System.out.println(
                            "Je moet een geldige kleur invullen!");
                }
            }
        }

        return vakken;
    }

    // Willekeurige geheime code maken
    public String[] randomKleur() {

        Random randomint = new Random();

        String[] verborgenVakken = new String[4];

        for (int teller = 0; teller < 4; teller++) {

            int randomNummer =
                    randomint.nextInt(kleur.length);

            verborgenVakken[teller] = kleur[randomNummer];
        }

        return verborgenVakken;
    }


public String[] controleerAntwoord(
        String[] vakken, String[] verborgenVakken, String[] controle) {

	String[] feedback = new String[4];
    boolean[] gebruikt = new boolean[4];

    // Eerst controleren of de kleur op de juiste positie staat
    for (int teller = 0; teller < 4; teller++) {
        feedback[teller] = controle[2];
    }

    for (int teller = 0; teller < 4; teller++) {
        if (vakken[teller].equalsIgnoreCase(verborgenVakken[teller])) {
            feedback[teller] = controle[0];
            gebruikt[teller] = true;
        }
    }

    // Daarna controleren op de verkeerde positie
    for (int teller = 0; teller < 4; teller++) {
        if (feedback[teller].equals(controle[0])) {
            continue;
        }

        for (int tweedeTeller = 0; tweedeTeller < 4; tweedeTeller++) {
            if (!gebruikt[tweedeTeller]
                    && vakken[teller].equalsIgnoreCase(verborgenVakken[tweedeTeller])) {
                feedback[teller] = controle[1];
                gebruikt[tweedeTeller] = true;
                break;
            }
        }
    }

    return feedback;
}
}


