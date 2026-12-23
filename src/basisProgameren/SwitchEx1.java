package basisProgameren;

import java.util.Scanner;

public class SwitchEx1 {

    public static void main(String args[]) {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("enter your month as number:");
    	int month = sc.nextInt();
    	switch(month) {
    	case(1):{
    		System.out.println("januari");
    		break;
    	}
    	case(2):{
    		System.out.println("februari");
    		break;
    	}
    	case(3):{
    		System.out.println("martch");
    		break;
    	}
    	case(4):{
    		System.out.println("april");
    		break;
    	}
    	case(5):{
    		System.out.println("may");
    		break;
    	}
    	case(6):{
    		System.out.println("june");
    		break;
    	}
    	case(7):{
    		System.out.println("juli");
    		break;
    	}
    	case(8):{
    		System.out.println("august");
    		break;
    	}
    	case(9):{
    		System.out.println("september");
    		break;
    	}
    	case(10):{
    		System.out.println("oktober");
    		break;
    	}
    	case(11):{
    		System.out.println("november");
    		break;
    	}
    	case(12):{
    		System.out.println("december");
    		break;
    	}
    	default:{
    		System.out.print("invalid Month");
    		}
    	
    	}
    }
}
