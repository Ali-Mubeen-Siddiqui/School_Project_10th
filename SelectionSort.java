/*SelectionSort.java*/
import java.util.*;

public class SelectionSort{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int n = arr.length;
        int num,minIndex=0,temp;
        System.out.println("\tSelection Sorter");
        for(int i = 0;i<n;i++){
            
            System.out.println("Enter a number in the array: ");
            num = sc.nextInt();
            arr[i] = num;
            
        
        }
        for(int i = 0;i<n-1;i++){
            minIndex=i;
            for(int j = i+1;j<n;j++){
                if(arr[j]<arr[minIndex]){
                    minIndex = j;
                    
                }
            }
            temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
        System.out.println("Sorted Array:");
        for (int i =0;i<n;i++){
        System.out.println(arr[i]);
        }    
    }
}