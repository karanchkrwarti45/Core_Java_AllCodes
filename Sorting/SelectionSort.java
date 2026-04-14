
import java.util.Scanner;

public class SelectionSort {

    public static void print(int arr[]){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of the array: ");
        int size = sc.nextInt();

        System.out.print("Enter all element of Array: ");
        int [] arr= new int[size];

        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt();
        }

        print(arr);

        for(int i=0; i<size-1; i++){
            int min = Integer.MAX_VALUE;
            int min_idx=-1;
            for(int j=i; j<size; j++){
                if(arr[j] < min){
                    min = arr[j];
                    min_idx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min_idx];
            arr[min_idx] = temp;
        }
        System.out.println("\nAfter Sorting : ");

        print(arr);
    }
}
