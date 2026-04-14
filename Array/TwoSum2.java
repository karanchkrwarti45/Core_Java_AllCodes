
import java.util.Scanner;

public class TwoSum2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter length: ");
        int length = sc.nextInt();

        System.out.print("Enter all elements of array: ");
        int[] arr = new int[length];
        for(int i=0; i<length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        for(int i=0; i<length; i++){
            for(int j=i+1; j<length; j++){
                if(arr[i] + arr[j] == target){
                    System.out.println("Elements is ["+arr[i]+","+arr[j]+"] at ["+i+","+j+"]th Index");
                }
            }
        }
    }
}
