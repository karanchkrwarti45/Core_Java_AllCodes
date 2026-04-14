
import java.util.Scanner;

public class PascalsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of number of rows or columns: ");
        int n = sc.nextInt();

        for(int i=0; i<=n; i++){

            for(int j=0; j<=n-i; j++){
                System.out.print(" "+" ");
            }

            for(int j=0; j<=i; j++){
                int icj = fact(i)/(fact(j)*fact(i-j));
                System.out.print(icj+"   ");
            }
            System.out.println();
        }
    }
    public static int fact(int x){
        int f = 1;
        for(int k =1; k<=x; k++){
            f*=k;
        }
        return f;
    }
}
