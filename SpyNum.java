/*SpyNum.java*/
import java.util.Scanner;

public class SpyNum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it is a spy number: ");
        int n = sc.nextInt();
        int temp = n;
        int sum=0,product=1,digit = 0;
        
        while(temp > 0){
            digit = temp%10;
            sum += digit;
            product *= digit;
            temp /= 10;
            
            
        }
        if (sum == product){
            System.out.println("It is a spy number.");
        }
        else{
            System.out.println("It is not a spy number.");
        }
        sc.close();
    }
}