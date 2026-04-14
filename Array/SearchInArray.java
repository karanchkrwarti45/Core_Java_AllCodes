
import java.util.Scanner;

public class SearchInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements pf arrays: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        for(int i=0; i<n; i++){
            if(target == arr[i]){
                System.out.println("Elements is Exits at "+i+"th index");
                break;
            }
        }
    }
}
