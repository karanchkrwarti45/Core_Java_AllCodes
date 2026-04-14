
import java.util.Scanner;

public class CoinsArrranging {

    public static int arrangeCoins(int n){
        int low=0,high=n,ans=0;
        while(low<=high){
            int k = low+(high-low)/2;
            int m = k*(k+1)/2;
            if(m==n) return (int) k;
            else if (m>n){
                high = k-1;
            }
            else{
                ans = k;
                low = k+1;
            }
        }
        return (int)ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of coins: ");
        int n = sc.nextInt();

        System.out.print("the complete row filled with coins is: "+arrangeCoins(n));
    }
}
