
import java.util.Scanner;

public class Search_In_RowColumn_Sorted_Mat {
    public static boolean searchTarget(int[][] arr,int target){
        int m = arr.length;
        int n = arr[0].length;
        int i=0,j=n-1;
        while(i<m && j>=0){
            if(arr[i][j] > target)  j--;
            else if(arr[i][j] < target) i++;
            else return true;
        }
        return false;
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
        System.out.print("Enter element to be searched: ");
        int target = sc.nextInt();
        
        System.out.println(searchTarget(arr,target));
    }
}

// T.C. = O(m+n)
