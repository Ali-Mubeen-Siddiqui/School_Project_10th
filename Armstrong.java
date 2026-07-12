/*Armstrong.java*/
import java.util.Scanner;

public class Armstrong{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it is an armstrong number: ");
        int n = sc.nextInt();
        int temp = n,d = 0,sum=0;
        
        while(temp > 0){
            d = temp%10;
            sum += d*d*d;
            temp /= 10;
            
        }
        if (sum == n){
            System.out.println("It is an armstrong number.");
        }
        else{
            System.out.println("It is not an armstrong number.");
        }
        sc.close();
    }
}