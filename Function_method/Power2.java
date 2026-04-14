
import java.util.Scanner;

public class Power2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Value of a: ");
        int a = sc.nextInt();

        System.out.print("Enter Value of b: ");
        int b = sc.nextInt();

        System.out.println(Math.pow(a,b));

    }
}
