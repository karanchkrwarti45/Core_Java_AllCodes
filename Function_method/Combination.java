
import java.util.Scanner;

public class Combination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Value of n: ");
        int n = sc.nextInt();

        System.out.print("Enter Value of r: ");
        int r = sc.nextInt();

        System.out.println("The value of this is : "+(comb(n)/(comb(r)*comb(n-r))));

    }
    public static int comb(int x){
        int fact =1;
        for(int i=1; i<=x; i++){
            fact*=i;
        }
        return fact;
    }
    
}
