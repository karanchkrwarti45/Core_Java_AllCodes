
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of arrays: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        // for(int l=0; l<n/2; l++){
        //     int temp2 = arr[l];   // This is also for swap array element
        //     arr[l] = arr[n-1-l];
        //     arr[n-1-l] = temp2;
        // }
        int i =0;
        int j=n-1;

        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }

        System.out.print("Reverse Array is: ");
        for(int k=0; k<n ; k++){
            System.out.print(arr[k]+" ");
        }
    }
}
