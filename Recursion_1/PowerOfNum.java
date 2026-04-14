
import java.util.*;

public class PowerOfNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n : ");
        int n = sc.nextInt();
        int r = reverse(n,0);
        int power2 = power(n,r);
        System.out.println(power2);
    }
    public static int reverse(int n,int rev){
        if(n==0) return rev;
        int ld = n%10;
        rev = rev*10 + ld;
        return reverse(n/10,rev);
    }
    public static int power(int a,int b){
        if(b==0) return 1;
        int call = power(a,b/2);
        if(b%2 == 0) return call*call;
        else return a*call*call;
    }
}
