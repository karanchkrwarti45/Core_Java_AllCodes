
import java.util.Arrays;
import java.util.Scanner;

public class TwoSum {

    public static void print(int arr[]){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array : ");
        int n = sc.nextInt();

        System.out.print("Enter element of array: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter Targeted value: ");
        int target = sc.nextInt();
        print(arr);
        Arrays.sort(arr);

        int i=0;
        int j=n-1;
        while(i<j){
            if(arr[i]+arr[j] == target){
                System.out.print("Position is: ["+i+","+j+"]");
                break;
            }
            else if(arr[i]+arr[j] > target){
                j--;
            }
            else{
                i++;
            }
        }
        
    }
}
