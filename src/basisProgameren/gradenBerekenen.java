
package basisProgameren;

import java.util.Scanner;

public class gradenBerekenen {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Typ 1 voor Fahrenheit naar Celsius");
        System.out.println("Typ 2 voor Celsius naar Fahrenheit");
        System.out.println("Typ 3 voor Fahrenheit naar Kelvin");
        System.out.println("Typ 4 voor Kelvin naar Fahrenheit");
        System.out.println("Typ 5 voor Kelvin naar Celsius");
        System.out.println("Typ 6 voor Celsius naar Kelvin");

        int keuze = sc.nextInt();
        System.out.print("vul de tempratuur in:");
        double graden = sc.nextDouble();

        double gradenAntwoord = brkn(keuze,graden);

        System.out.println("Het resultaat is: " + gradenAntwoord);

    }

    public static double brkn(int berekening, double graden) {
    	Scanner sc = new Scanner(System.in);
  
        double gradenAntwoord = 0;

        switch(berekening) {

            case 1:
                gradenAntwoord = (graden - 32) * 5.0 / 9.0;
                break;

            case 2:
                gradenAntwoord = (graden * 9.0 / 5.0) + 32;
                break;

            case 3:
                gradenAntwoord = (graden + 459.67) * 5.0 / 9.0;
                break;

            case 4:
                gradenAntwoord = (graden - 273.15) * 1.8 + 32;
                break;

            case 5:
                gradenAntwoord = graden - 273.15;
                break;

            case 6:
                gradenAntwoord = graden + 273.15;
                break;

            default:
                System.out.println("Not valid");
                break;
        }

        return gradenAntwoord;
}
    }
