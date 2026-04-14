
import java.util.Scanner;

public class Matrix_Multiply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row size of matrix 1: ");
        int r = sc.nextInt();
        System.out.print("Enter column size of matrix 1: ");
        int c = sc.nextInt();
        System.out.println("Enter element of matrix 1: ");
        int[][] arr = new int[r][c];
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter row size of matrix 2: ");
        int r1 = sc.nextInt();
        System.out.print("Enter column size of matrix 2: ");
        int c1 = sc.nextInt();
        System.out.println("Enter element of matrix 2: ");
        int[][] brr = new int[r1][c1];
        for(int i=0; i<r1; i++){
            for(int j=0; j<c1; j++){
                brr[i][j] = sc.nextInt();
            }
        }
        System.out.println();
        System.out.println("First Matrix : ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Second Matrix : ");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                System.out.print(brr[i][j]+" ");
            }
            System.out.println();
        }
        matrixMulplier(arr,brr);
    }
    public static void matrixMulplier(int[][] arr,int[][] brr){
        int r = arr.length,c=arr[0].length;
        int c1=brr[0].length;
        int [][] crr = new int[r][c1];
        for(int i=0;i<r;i++){
            for(int j=0;j<c1;j++){
                crr[i][j]=0;
                for(int k =0;k<c;k++){
                    crr[i][j]+=arr[i][k]*brr[k][j];
                }
            }
        }
        System.out.println();
        System.out.println("Final Matrix: ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c1;j++){
                System.out.print(crr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
