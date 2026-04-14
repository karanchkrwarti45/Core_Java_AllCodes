
import java.util.Scanner;

public class Rotate_By_90 {
    public static void rotateBy90Degree(int arr[][]){
        for(int i=1;i<arr.length;i++){
            for(int j=0;j<i;j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for(int i=0;i<arr.length;i++){
            int stCol = 0,endCol = arr[0].length-1;
            while(stCol<endCol){
                int temp = arr[i][stCol];
                arr[i][stCol] = arr[i][endCol];
                arr[i][endCol]=temp;
                stCol++;
                endCol--;
            }
        }
        System.out.println("90 Degree Rotated Array is: ");
        for(int []a : arr){
            for(int ele : a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row or column size: ");
        int r = sc.nextInt();
        System.out.println("Enter element of array: ");
        int[][] arr = new int[r][r];
        for(int i=0;i<r;i++){
            for(int j=0;j<r;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        rotateBy90Degree(arr);
    }
}
