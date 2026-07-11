/*RightAngleNum.java*/
import java.util.Scanner;

public class RightAngleNum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to draw pattern: ");
        int n = sc.nextInt();
        for(int i = 1;i<=n ;i++){
            for(int j = 1;j<=i;j++){
                System.out.print(j + " ");
            }
            System.out.println();
            
        }
        sc.close();
        
    }
}