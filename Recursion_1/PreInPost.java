
import java.util.Scanner;

public class PreInPost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();
        pip(n);
    }
    public static void pip(int n){      //pip = performance improove program (in company)
        if(n==0) return;
        System.out.print("pre "+n+" ");
        pip(n-1);
        System.out.print("In "+n+" ");
        pip(n-1);
        System.out.print("post "+n+" ");
    }
}
