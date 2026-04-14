
import java.util.Scanner;

public class ReverseOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n : ");
        int n = sc.nextInt();
        System.out.println("Reversed number is : "+reverse(n,0));
    }
    public static int reverse(int n,int rev){
        if(n==0) return rev;
        int ld = n%10;
        rev = rev*10 + ld;
        return reverse(n/10,rev);
    }
}
