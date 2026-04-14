
import java.util.Scanner;

public class BinarySearch_Des {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements in array in descending Order: ");
        int[] arr = new int[n];

        for(int i=0;i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value to be searched : ");
        int target = sc.nextInt();
        boolean flag = false;
        int low = 0;
        int high = n-1;
        while(low <= high){
            int mid = (low + high)/2;
            if(arr[mid] < target){
                high = mid -1;
            }
            else if(arr[mid] > target){
                low = mid +1;
            }
            else{
                System.out.print("Element found in "+(mid+1)+"th Position.");
                flag = true;
                break;
            }
        }
        if(flag == false){
            System.out.print("Element is not Exist in this array.");
        }
    }
}
