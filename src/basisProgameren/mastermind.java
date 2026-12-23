
package basisProgameren;

import java.util.Scanner;

public class mastermind {

    public static void main(String[] args) {

        masermindRandomizer randomizer = new masermindRandomizer();
        Scanner sc = new Scanner(System.in);

        String opnieuw;

        // Do-while: het spel opnieuw kunnen spelen
        do {

            String[] vakken = new String[4];

            String[] controle = {"zwart", "wit", "niks"};

            // Nieuwe geheime code maken bij iedere ronde
            String[] verborgenVakken = randomizer.randomKleur();

            boolean[] heeftGelijk = {false, false, false, false};

            // Maximaal 10 pogingen
            for (int loop = 1;
                    (heeftGelijk[0] == false || heeftGelijk[1] == false
                    || heeftGelijk[2] == false || heeftGelijk[3] == false)
                    && loop <= 10; loop++) {

                System.out.print("Kies 4 kleuren ronde " + loop);
                System.out.println(" (Blauw,Groen,Paars,Oranje,geel,rood)");
                System.out.println("================");

                vakken = randomizer.userInput(sc);

                // Feedback controleren
                String[] feedback =
                        randomizer.controleerAntwoord(vakken, verborgenVakken, controle);

                for (int teller = 0; teller < 4; teller++) {

                    System.out.println("Pion " + (teller + 1)
                            + ": " + feedback[teller]);

                    heeftGelijk[teller] =
                            feedback[teller].equals(controle[0]);
                }

                System.out.println("");
            }

            // Controleren of speler gewonnen heeft
            if (heeftGelijk[0] && heeftGelijk[1]
                    && heeftGelijk[2] && heeftGelijk[3]) {

                System.out.println("================");
                System.out.println("Je hebt gewonnen!");

            } else {

                System.out.println("================");
                System.out.println("Je hebt verloren!");

                System.out.print("De geheime code was: ");

                for (String kleur : verborgenVakken) {
                    System.out.print(kleur + " ");
                }

                System.out.println();
            }

            // Nieuwe feature: opnieuw spelen
            System.out.println("================");
            System.out.println("Wil je opnieuw spelen? (ja/nee)");

            opnieuw = sc.next();

        } while (opnieuw.equalsIgnoreCase("ja"));


    }
}