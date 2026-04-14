
import java.util.Scanner;

public class SingleAmong_Couple {

    public static int findSingles(int arr[]){
        int n= arr.length;
        if(n==1)  return arr[0];
        if(arr[0] != arr[1]) return arr[0];
        if(arr[n-1] != arr[n-2]) return arr[n-1];

        int low = 0,high=n-1;
        while (low <= high){
            int mid  = low + (high-low )/2;
            if(arr[mid] != arr[mid-1] && arr[mid] != arr[mid+1]) return arr[mid];

            int f = mid,s=mid;
            if(arr[mid] == arr[mid-1]) f = mid-1;
            else s = mid+1;

            int leftCount = f-low;
            int rightCount = high - s;

            if(leftCount%2 == 0) low = s+1;
            else if (rightCount%2 == 0)high = f-1;

        }
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of Array: ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("The answer is : "+findSingles(arr));
    }
}
