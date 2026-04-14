
import java.util.Scanner;

public class Kth_Missing_Num {

    public static int kthMissing(int arr[],int k){
        int low =0,high=arr.length-1;
        while(low<=high){
            int mid = (low+high)/2;
            int correctNum = mid+1;
            int missingNum = arr[mid] - correctNum;
            if(missingNum >= k)  high = mid-1;
            else low =mid+1;
        }
        return high+1+k;  //high+1+k == low+k
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int n = sc.nextInt();
        System.out.print("Enter element of array: ");
        //[2 3 4 7 11] k=5  the output is 9
        //[1 2 3] k=2 then output is 5
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter value of k which refer the which missing positive number you need: ");
        int k = sc.nextInt();
        System.out.print("The "+k+"th missing positive value in array is : "+kthMissing(arr,k));
    }
}
