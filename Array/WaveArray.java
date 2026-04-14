
import java.util.Scanner;

public class WaveArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all the elements of arrays in sorted form: ");
        int[] arr = new int[n];
        
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int temp;
        if(n % 2 == 0){
            for(int i=0; i<n; i+=2){
                temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
        }
        else{
            for(int i=0; i<n-1; i+=2){
                temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
        }
        for(int i=0; i<n; i++){
            System.out.print(arr[i] +" ");
        }
    }
}
