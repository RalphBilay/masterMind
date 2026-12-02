package basisProgameren;
import java.util.ArrayList;

public class ArrayListEx2 {
    public static void main(String args[]) {
    	ArrayList<Integer> Cijfers = new ArrayList<Integer>();  
    	Cijfers.add(1);
    	Cijfers.add(2);
    	Cijfers.add(3);
    	Cijfers.add(4);
    	Cijfers.add(5);
    	for(int i = 0; i<Cijfers.size();i++) {
    		if((Cijfers.get(i) %2)!= 0) {
    			System.out.println(Cijfers.get(i));
    		}

    	}
    	for(int Cijfer: Cijfers) {
    		System.out.println(Cijfer);
    	}
        
        
        
        
         
    }
}
