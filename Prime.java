/*Prime.java*/
import java.util.Scanner;

public class Prime{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it is a prime number:");
        int n = sc.nextInt();
        int count = 0;
        if (n==1){
            System.out.println("1 is neither prime nor composite.");
            System.exit(0);
            
        }
        for(int i = 1;i<=n;i++){
            if (n%i == 0){
                count++;
            }
        }
        if(count == 2){
            System.out.println("The number is prime.");
        }
        else{
            System.out.println("The number is not prime. ");
        }
        sc.close();
        
    }
}