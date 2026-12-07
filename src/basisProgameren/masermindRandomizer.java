package basisProgameren;

import java.util.Scanner;
import java.util.Random;

public class masermindRandomizer {
	String[] kleur = { "blauw", "groen", "geel", "rood", "paars", "oranje" };

	public boolean controllerenOfWaardeInVerzamelingZit(String userAntwoord) {
		for (String element : kleur) {
			if (element.equalsIgnoreCase(userAntwoord)) {
				return true;
			}
		}
		return false;

	}

	public String[] userInput() {
		Scanner sc = new Scanner(System.in);
		String[] vakken = new String[4];
		for (int teller = 0; teller < 4; teller++) {
			System.out.print("- Pion " + (teller + 1) + " :");
			vakken[teller] = sc.next();
			if(!controllerenOfWaardeInVerzamelingZit(vakken[teller]))
			{
				System.out.println("je moet een kleur invullen");
			 teller--;	
			}	
//			vakken[teller] = masermindRandomizer.user();
		}
		return vakken;
	}

	public String[] randomKleur() {
		Random randomint = new Random();
		String[] verborgenVakken = new String[4];
		for (int teller = 0; teller < 4; teller++) {
		int randomNummer = randomint.nextInt(kleur.length);
		verborgenVakken[teller] = kleur[randomNummer];
		}
		return verborgenVakken;
	}
}

//	public boolean isValid(String antwoord){
//		
//
//		for (int i = 1; i>=3 ; i++)	{
//
//	if(antwoord.equalsIgnoreCase(kleur[0] || kleur[1] || kleur[2] || kleur[3] || kleur[4] || kleur[5])) 
//	{
//		 return true;
//	}
//	else {
//		return false;
//	}
//		}
//	}