
import java.util.Scanner;

public class Floor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array in sorted form: ");
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value to be searched: ");
        int target = sc.nextInt();

        int low=0,high=n-1,idx=-1;

        while(low<=high){
            int mid=(low+high)/2;

            if(arr[mid] > target) {
                high = mid-1;
            }
            else if(arr[mid] <= target){
                idx = mid;
                low = mid+1;
            }
        }
        System.out.print("The floor of "+target+" is "+arr[idx]+" which is in "+(idx+1)+"th position in the array.");
        if(idx == -1){
            System.out.println("Element is not exist in the array.");
        }
    }
}
