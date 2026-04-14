
import java.util.Scanner;

public class DuplicateNum2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of array: ");
        int n = sc.nextInt();

        int sum1 = (n*(n-1))/2;

        System.out.print("Enter element of array from 1 to n-1 but one number should be twice: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int sum2 = 0;
        for(int i=0; i<n; i++){
            sum2 = sum2 + arr[i];
        }

        System.out.print("The Duplicate number is "+(sum2-sum1));
    }    
}

