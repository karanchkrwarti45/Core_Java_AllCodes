
import java.util.Scanner;

public class Search_in_Matrix {

    public static boolean searchMatrix(int[][] arr, int target) {
     int rows = arr.length,cols=arr[0].length;
        int low = 0,high = rows*cols-1;
        while(low<=high){
            int mid = (low+high)/2;
            int rowMid=mid/cols,colMid=mid%cols;
            if (arr[rowMid][colMid] == target) return true;
            else if(arr[rowMid][colMid] < target) low = mid+1;
            else high = mid-1;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of row: ");
        int m = sc.nextInt();
        System.out.print("Enter size of columns: ");
        int n = sc.nextInt();
        System.out.print("Enter element of matrix: ");
        int[][] arr = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter number to be searched: ");
        int x = sc.nextInt();
        System.out.print("Answer is : "+searchMatrix(arr,x));
    }
}
