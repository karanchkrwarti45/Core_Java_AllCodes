
import java.util.Scanner;

public class MaximumElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of Array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array : ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int max = arr[0];     // int max = Integer.MIN_VALUE;
        for(int i=1; i<n; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        System.out.println("maximum Element is : "+max);
    }
}
