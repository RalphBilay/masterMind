package basisProgameren;

import java.util.Scanner;

import java.util.Random;


public class RockPaperScissor {

    public static void main(String[] args) {
    	
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        boolean hasWon= false;
        String answer = "!!!" ;
        String answer2;
        do {
	        int getal = rand.nextInt(3);
	        
	        if(getal==0) { answer = "Rock";}
	        else if(getal==1) {answer = "Paper";}
	        else if(getal==2) {answer = "Scissor";}
	        
	        System.out.println("Choose a number: 0=Rock, 1=paper, 2=Scissor");
	        int user = sc.nextInt();
	        
	        if(user==0) { answer2 = "Rock"; System.out.println("you chose: " + answer2 );}
	        else if(user==1) {answer2 = "Paper";System.out.println("you chose: " + answer2 );}
	        else if(user==2) {answer2 = "Scissor";System.out.println("you chose: " + answer2 );}
	        else {System.out.println( "not valid");}
	        System.out.println("bot chose: " + answer);
	        
	        if(getal == user) {System.out.println("tie");}
	        else if(getal==1 && user==2){ System.out.println("you won!"); hasWon = true;}
	        else if(getal==0 && user==1){ System.out.println("you won!"); hasWon = true;}
	        else if(getal==2 && user==0){ System.out.println("you won!"); hasWon = true;}
	        
	        else if(getal==2 && user==1){ System.out.println("bot has won!");}
	        else if(getal==1 && user==0){ System.out.println("bot has won!");}
	        else if(getal==0 && user==2){ System.out.println("bot has won!");}
	        }
	       while(hasWon == false);
        
    	
    	
    	
    	
    	
    	
    	
    	
  

    }
}
