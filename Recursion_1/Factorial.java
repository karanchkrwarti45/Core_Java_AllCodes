
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number whose factoiral to be calculated : ");
        int n = sc.nextInt();
        System.out.println("The factorial of given number is : "+factorial(n));
    }
    public static int factorial(int n){
        if (n==1 || n==0) return 1;
        return n*factorial(n-1);
    }
}
