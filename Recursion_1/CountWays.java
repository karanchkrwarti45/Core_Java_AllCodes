
import java.util.Scanner;

public class CountWays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of stairs : ");
        int n = sc.nextInt();
        System.out.println("The number of ways to reach the nth stairs is : "+countWays(n));
    }
    public static int countWays(int n){
        if (n<=2) return n;
        if(n==3) return 2;
        return countWays(n-1) + countWays(n-2)+countWays(n-3);
    }
}
