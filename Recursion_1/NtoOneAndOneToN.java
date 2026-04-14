
import java.util.Scanner;

public class NtoOneAndOneToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        print(n);
        // descending(n);
        // ascending(n);
    }
    public static void print(int n){
        if (n==0) return;
        System.out.print(n+" ");
        print(n-1);
        if(n==1) return;
        System.out.print(n+" ");
    }
    // public static void descending(int n){
    //     if (n==0) return;
    //     System.out.println(n);
    //     descending(n-1);
    // }
    // public static void ascending(int n){
    //     if (n==0) return;
    //     ascending(n-1);
    //     System.out.println(n);
    // }
}
