
import java.util.Scanner;

public class Search_in_Sor_Rotated {

    public static int Search(int arr[] , int target){

        int low =0,high=arr.length-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(mid == target) return mid;
            else if(arr[low] <= arr[mid]){
                if(arr[low] <= target && target <arr[mid]) high = mid-1;
                else low = mid+1;
            }
            else{
                if(arr[mid] < target && target <= arr[high]) low = mid+1;
                else high = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("enter size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array: ");
        //[5 6 7 8 9 10 1 2 3] n=9
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value whose position to be seacrhed : ");
        int target = sc.nextInt();

        System.out.print("index is : "+Search(arr,target));
    }
}
