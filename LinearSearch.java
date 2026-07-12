/*LinearSearch.java*/
import java.util.Scanner;

public class LinearSearch{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int n = arr.length;
        int num;
        System.out.println("\tLinear Searcher");
        for(int i = 0;i<n;i++){
            
            System.out.println("Enter a number in the array: ");
            num = sc.nextInt();
            arr[i] = num;
        }
        System.out.println("Enter the number you want to search");
        boolean flag = false;
        int goal = sc.nextInt();
        int at = 0;
        
        for (int i = 0;i<n;i++){
            if(arr[i] == goal){
                flag = true;
                at = i;
                break;
            }
        }
        if (flag){
            System.out.println("The number " + goal + " found at " + at);
            
        }
        else{
            System.out.println("number not found");
            
        }
        sc.close();
    }
}