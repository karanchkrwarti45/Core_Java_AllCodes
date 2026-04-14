
import java.util.ArrayList;
import java.util.Scanner;

public class Spiral_Order_of_Matrix {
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
        System.out.println("Spiral Order is: ");
        System.out.print(spirallyTraverse(arr));
    }
    public static ArrayList<Integer> spirallyTraverse(int[][] arr){
        ArrayList <Integer> ans = new ArrayList<>();

        int m = arr.length;
        int n = arr[0].length;
        int fR = 0, lR = m-1, fC=0 , lC=n-1;
        while(fR <= lR  && fC<=lC){
            for(int j=fC;j<=lC;j++){
                ans.add(arr[fR][j]);
            }
            fR++;
            if(fR>lR || fC>lC)  break;
            for(int i=fR;i<=lR; i++){
                ans.add(arr[i][lC]);
            }
            lC--;
            if(fR>lR || fC>lC)  break;
            for(int j=lC;j>=fC;j--){
                ans.add(arr[lR][j]);
            }
            lR--;
            if(fR>lR || fC>lC)  break;
            for(int i=lR;i>=fR;i--){
                ans.add(arr[i][fC]);
            }
            fC++;
        }
        return ans;
    }
}
