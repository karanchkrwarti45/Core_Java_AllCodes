
import java.util.Scanner;

public class CheckSort{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter Element of Array: ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Your Array is : ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        boolean flag = true;
        for(int i=0; i<n-1; i++){
            if(arr[i] > arr[i+1]){
                System.out.println("Unsorted Array.");
                flag = false;
                break;
            }
        }
        if(flag == true){
            System.out.println("Sorted Array.");
        }
    }
}