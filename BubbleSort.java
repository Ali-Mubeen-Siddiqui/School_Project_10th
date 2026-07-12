/*BubbleSort.java*/
import java.util.Scanner;

public class BubbleSort{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int n = arr.length;
        int num;
        System.out.println("\tBubble Sorter");
        for(int i = 0;i<n;i++){
            
            System.out.println("Enter a number in the array: ");
            num = sc.nextInt();
            arr[i] = num;
            
        
        }
        
        int temp;
        
        for(int pass = 0;pass< n - 1;pass++){
            for(int i= 0;i<n - 1- pass;i++){
                if (arr[i] > arr[i+1]){
                    temp = arr[i+1];
                    arr[i+1] = arr[i];
                    arr[i] = temp;
                    
                }
                
                
            }
        }
        System.out.println("Sorted Array:");
        for (int i =0;i<n;i++){
        System.out.println(arr[i]);
        }    
    }
}