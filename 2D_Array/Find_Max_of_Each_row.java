
import java.util.Scanner;

public class Find_Max_of_Each_row {
    public static void maxElement(int arr[][]){
        int maxSum = 0;
        int row = -1;
        for(int i=0; i<arr.length; i++){
            int max = Integer.MIN_VALUE;
            for(int j=0; j<arr[0].length;j++){
                if(max < arr[i][j]){
                    max = arr[i][j];                }
            }
            if(maxSum < max){
                maxSum = max;
                row =i;
            }
        }
        System.out.println("the largest element is "+maxSum+" of "+(row+1)+"th row");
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
        maxElement(arr);
    }
}
