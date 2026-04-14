
import java.util.Scanner;

public class DuplicateNum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of array: ");
        int n = sc.nextInt();

        System.out.print("Enter element of array from 1 to n-1 but single number should be twice: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        boolean[] flag = new boolean[n];


        for(int i=0; i<n; i++){
            int ele = arr[i];
            if(flag[ele] == true){
                System.out.print("Duplicate Number: "+arr[i]);
                break;
            }
            else{
                flag[ele] = true;
            }
        }
    }
}