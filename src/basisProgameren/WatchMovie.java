/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package basisProgameren;

import java.util.Scanner;

/**
 *
 * @author anshenoy
 */
public class WatchMovie {

    public static void main(String args[]) {
    	Scanner sc = new Scanner(System.in);
        System.out.print("Enter the movie ticket price: ");
        double price = sc.nextDouble();
        System.out.print("Enter the movie rating: ");
        double rating = sc.nextDouble();
        if(price >=12 && rating ==5 ) {
        	System.out.println("I'm intrested in watching the movie");
        }
        else {
        	System.out.println("I'm not intrested in watching the movie");
        }

    }
}
