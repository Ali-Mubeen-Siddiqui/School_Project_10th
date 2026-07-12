/*ReverseStringLoop.java*/
import java.util.Scanner;

public class ReverseStringLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word to reverse: ");
        String original = sc.next();
        String reversed = ""; 

        
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }

        System.out.println("Reversed: " + reversed); 
    }
}
