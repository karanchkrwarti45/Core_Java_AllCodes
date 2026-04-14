
import java.util.Scanner;

public class MaxIn2D_Array {

    public static int foundMax(int arr[][]){
        int max = Integer.MIN_VALUE;
        for (int[] arr1 : arr) {
            for (int j = 0; j<arr[0].length; j++) {
                if (max < arr1[j]) {
                    max = arr1[j];
                }
            }
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row size of 2d array: ");
        int r = sc.nextInt();
        System.out.print("Enter column size of 2d array: ");
        int c = sc.nextInt();
        System.out.println("Enter element of 2d Array: ");
        int[][] arr = new int[r][c];
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("MaximumElement in array: "+foundMax(arr));
    }
}
