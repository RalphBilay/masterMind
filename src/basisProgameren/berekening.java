package basisProgameren;

import java.util.Scanner;
public class berekening {
	Scanner sc = new Scanner(System.in);
	public double brkn(int berekening, double graden) {
		double gradenAntwoord;
		
		switch(berekening) {
		case(1):{
			System.out.println("enter Faherenheit");
			graden = sc.nextDouble();
			gradenAntwoord = (graden-32)* 5/9;
			break;
		}
		case(2):{
			System.out.println("enter Faherenheit");
			graden = sc.nextDouble();
			gradenAntwoord = (graden* 9/5)+ 32;
			break;
		}
		case(3):{
			System.out.println("enter Faherenheit");
			graden = sc.nextDouble();
			gradenAntwoord = (graden + 459.67) * 5/9;
			break;
		}
		case(4):{
			System.out.println("enter Faherenheit");
			graden = sc.nextDouble();
			gradenAntwoord = (graden - 273.15) * 1.8 + 32;
			break;
		}
		case(5):{
			System.out.println("enter Faherenheit");
			graden = sc.nextDouble();
			gradenAntwoord = graden - 273.15;
			break;
		}
		case(6):{
			System.out.println("enter Faherenheit");
			graden = sc.nextDouble();
			gradenAntwoord = graden  + 273.15;
			break;
		}
		default:{
			System.out.println("not valid");
		}
		
		}
		return gradenAntwoord;
	}
}
