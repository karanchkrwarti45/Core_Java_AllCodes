
import java.util.Scanner;

public class SelectionSort2 {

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

        for(int i=size-1; i>0; i--){
            int max = Integer.MIN_VALUE;
            int max_idx=-1;
            for(int j=i; j>=0; j--){
                if(arr[j] > max){
                  max = arr[j];
                  max_idx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[max_idx];
            arr[max_idx] = temp;
        }
        System.out.println("\nAfter Sorting : ");

        print(arr);
    }
}
