
import java.util.Arrays;
import java.util.Scanner;

public class SecondLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array size: ");
        int n= sc.nextInt();


        System.out.print("Enter all elements of Array: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);

        for(int i=n-2; i>=0 ; i--){
            if(arr[i] < arr[n-1]){
                System.out.println("Second max = "+arr[i]);
                break;
            }
        }
    }
}
