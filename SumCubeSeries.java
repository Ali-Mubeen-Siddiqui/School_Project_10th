
/*SumCubeSeries.java*/
import java.util.Scanner;

public class SumCubeSeries{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = sc.nextInt();
        int sum = 0;
        
        for (int i = 1;i<=n;i++){
            sum += i*i*i;
        }
        System.out.println("Sum of the series is : " + sum);
        sc.close();
    }
    
}