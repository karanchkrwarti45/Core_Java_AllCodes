
import java.util.Scanner;

public class MinimumElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of Array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array : ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int min = arr[0];     // int min = Integer.MAX_VALUE;
        for(int i=1; i<n; i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }
        System.out.println("maximum Element is : "+min);
    }
}
