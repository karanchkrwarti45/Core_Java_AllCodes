
import java.util.Scanner;

public class FindMax_Sum {
    public static void rowFound(int [][] arr){
        int sum =0;
        int row = 0;
        for(int i=0; i<arr.length; i++){
            int preSum =0;
            for(int j=0; j<arr[0].length; j++){
                preSum+=arr[i][j];
            }
            if(preSum > sum){
                sum = preSum;
                row = i;
            }
        }
        System.out.print((row+1)+"th row is a row which has maximum sum and sum is : "+sum);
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
        rowFound(arr);
    }
}
