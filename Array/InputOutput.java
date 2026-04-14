
import java.util.Scanner;

public class InputOutput{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[7];

        System.out.print("Enter the all elemnets of arrays: ");
        for(int i=0;i<7;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<7; i++){
            System.out.print(arr[i]+" ");
        }

    }
}