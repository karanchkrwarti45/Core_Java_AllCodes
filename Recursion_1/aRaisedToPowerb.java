
import java.util.Scanner;

public class aRaisedToPowerb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of a : ");
        int a = sc.nextInt();
        System.out.print("Enter value of b : ");
        int b = sc.nextInt();
        int ans=power(a,b);
        System.out.println(ans);
    }
    public static int power(int a,int b){
        if(b==0) return 1;
        int call = power(a,b/2);
        if(b%2 == 0) return call*call;
        else return a*call*call;
    }
    // public static int power(int a,int b){
    //     if(b==0) return 1;
    //     int ans = a*power(a,b-1);
    //     return ans;
    // }
}
