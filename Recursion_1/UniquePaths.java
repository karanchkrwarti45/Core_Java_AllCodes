
import java.util.Scanner;

public class UniquePaths {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int r = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int c = sc.nextInt();
        System.out.println("total ways to reach goal is : "+uniquePaths(r,c));
    }
    public static int uniquePaths(int m,int n){
        if(m==1 || n==1) return 1;
        return uniquePaths(m-1,n)+uniquePaths(m,n-1);
    }
    // public static int uniquePaths(int m,int n){
    //     if(m==1 && n==1) return 1;
    //     if(m==0 || n==0) return 0;
    //     return uniquePaths(m,n-1)+uniquePaths(m-1,n);
    // }
    
}
