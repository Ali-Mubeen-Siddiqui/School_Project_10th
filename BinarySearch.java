/*BinarySearch.java*/
import java.util.Scanner;

public class BinarySearch{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int n = arr.length;
        int num;
        System.out.println("\tBinary Searcher");
        for(int i = 0;i<n;i++){
            
            System.out.println("Enter a number in the array: ");
            num = sc.nextInt();
            arr[i] = num;
        }
        System.out.println("Enter the number you want to search");
        boolean flag = false;
        int goal = sc.nextInt();
        int at = 0;
        
        int low=0,high=n-1,mid;
        
        while(low<=high){
            mid=(low+high)/2;
            if(arr[mid] == goal){
                flag = true;
                at = mid;
                break;
            }
            else if(arr[mid] >goal){
                high = mid-1;
            }
            else{
                low = mid+1;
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