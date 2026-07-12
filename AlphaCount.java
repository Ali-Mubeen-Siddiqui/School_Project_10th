/*AlphaCount.java*/
import java.util.Scanner;


public class AlphaCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word to count its alphabets: ");
        String word = sc.next();
        
     
        int totalChars = word.length(); 
        
        System.out.println("Total characters: " + totalChars); 
    }
}
