package basisProgameren;

import java.util.Random;

public class FlipCoin {

    public static void main(String[] args) {

        // 50% chance heads, 50% chance tails
        Random rand = new Random();
        
        boolean chance = rand.nextBoolean();
        String outcome;
        if(chance==true) {
        	outcome = "tails";
        }
        else {
        	outcome = "heads";
        }
        System.out.println(outcome);
        
        }
    }

