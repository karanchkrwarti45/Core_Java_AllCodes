
import java.util.Scanner;

public class NegativeMember {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.print("Enter the all Element of array: ");
        for(int i=0; i<size ; i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<size; i++){
            if(arr[i] < 0){
                System.out.print(arr[i]+" ");
            }
        }
        
    }
}
