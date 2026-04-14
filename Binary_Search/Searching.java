
import java.util.Scanner;

// public static 

public class Searching{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sie of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array in sorted order: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value to be searched: ");
        int target = sc.nextInt();

        boolean search = false;
        int low = 0;
        int high = n-1;
        while(low <= high){
            int mid = (low + high)/2;

            if(arr[mid] > target){
                high = mid - 1;
            }
            else if(arr[mid] < target){
                low = mid + 1;
            }
            else{
                System.out.print("Data Found at "+(mid+1)+"th position.");
                search = true;
                break;
            }
        }

        if(search == false){
            System.out.print("Data Not Found !");
        }
    }
}