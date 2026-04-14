
import java.util.Scanner;

public class Snake_column_Wise {
    public static void snakeFormat(int arr [][]){
        for(int j =0;j<arr[0].length;j++){
            if(j%2 == 0){
                for(int i=0;i<arr.length;i++){
                  System.out.print(arr[i][j]+" ");
                }
            }
            else{
                for(int i=arr.length-1;i>=0;i--){
                  System.out.print(arr[i][j]+" ");
                } 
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
        snakeFormat(arr);
    }
}
