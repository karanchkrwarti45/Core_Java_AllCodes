
import java.util.Scanner;

public class Transpose_Matrix {
    public static void transposeMatrix(int[][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<=i;j++){
                if(i != j){
                    int temp = arr[i][j];
                    arr[i][j] = arr[j][i];
                    arr[j][i] = temp;
                }
            }
        }
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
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
        transposeMatrix(arr);
    }
}
