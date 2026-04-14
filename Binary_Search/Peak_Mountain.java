
import java.util.Scanner;

public class Peak_Mountain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements in array in mountain form: ");
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int low=0;
        int high = n-1;
        while(low<=high){
            int mid = (low+high)/2;

            if(arr[mid] > arr[mid-1] && arr[mid] > arr[mid+1]){
                System.out.print("Peak element in array is : "+arr[mid]);
                break;
            }else if(arr[mid] > arr[mid-1] && arr[mid] < arr[mid+1]){
                low = mid +1;
            }
            else{
                high = mid-1;
            }
        }
    }
}
