
import java.util.Scanner;
public class SumOfOneToN {
    //static int n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number where you have to print number : ");
        int n = sc.nextInt();
        System.out.println("Sum is: "+print(n,0));
        //print(1,n);
    }
    public static int print(int n,int sum){
        if(n==0) return sum;   //base case
        sum = sum+n;
        return print(n-1,sum);  //call
    }
    // public static void print(int x){
    //     if(x>n) return;
    //     System.out.print(x+" ");
    //     print(x+1);
    // }
    // public static void print(int x,int n){
    //     if(x>n) return;
    //     System.out.print(x+" ");
    //     print(x+1);
    // }
}
