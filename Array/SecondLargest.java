
import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);

        System.out.print("Enter length: ");
        int size = sc.nextInt();

        System.out.print("Enter all elements of Array: ");
        int[] arr = new int[size];

        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;

        for(int i=0; i<size; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        int smax = Integer.MIN_VALUE;
        for(int i=0; i<size; i++){
            if(arr[i] >smax && arr[i] != max){
                smax = arr[i];
            }
        }
        System.out.println("The Max element of Array is : "+max+" And Second max element of array is: "+smax);
    }
}
