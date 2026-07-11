/* Roman.java*/
import java.util.Scanner;

public class Roman{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("\tNormal to Roman Convertor");
        System.out.println("Enter a number from 1 to 10");
  	int n = sc.nextInt();
  	
  	switch(n){
  	    case 1:
  	    	System.out.println("Roman equivalent: I");
  	    	break;
  	    case 2:
  	    	System.out.println("Roman equivalent : II");
  	    	break;
  	    case 3:
  	    	System.out.println("Roman equivalent: III");
  	    	break;
  	    case 4:
  	    	System.out.println("Roman equivalent: IV");
  	    	break;
  	    case 5:
  	    	System.out.println("Roman equivalent: V");
  	    	break;
  	    case 6:
  	    	System.out.println("Roman equivalent: VI");
  	    	break;
  	    case 7:
  	    	System.out.println("Roman equivalent : VII");
  	    	break;
  	    case 8:
  	    	System.out.println("Roman equivalent: VIII");
  	    	break;
  	    case 9:
  	    	System.out.println("Roman equivalent: IX");
  	    	break;
  	    case 10:
  	    	System.out.println("Roman equivalent: X");
  	    	break;
  	    default:
  	    	System.out.println("invalid no.");
  	    	
  	}
  	sc.close();
  	       
        
    }
}