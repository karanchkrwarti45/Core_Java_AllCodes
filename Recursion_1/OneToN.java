
import java.util.Scanner;

public class OneToN {
    //static int x =10;   Global variable declaration(this variable can accessible by any function)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number where you have to print number : ");
        int n = sc.nextInt();
        print(1,n);
    }
    public static void print(int x,int n){
        if(x>n) return;
        System.out.println(x);
        print((x+1),n);
    }
}
