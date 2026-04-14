
import java.util.Scanner;

public class LcmFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int pro = a*b;
        int gcd = lcm(a,b);
        System.out.println("LCM is : "+pro/gcd);
    }
    public static int lcm(int a,int b){
        if(a==0) return b;
        return lcm(b%a , a);
    }

}
