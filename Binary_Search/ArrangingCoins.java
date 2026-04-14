
import java.util.Scanner;

public class ArrangingCoins {

    public static int sqrt(long n){
        if(n==0) return 0;
        long lo=1,high=n;
        while(lo<=high){
            long mid=lo+(high-lo)/2;
            if(mid == n/mid) return (int)mid;
            else if (mid > n/mid) high = mid-1;
            else lo = mid+1;
        }
        return (int)high;
    }

    public static int arrangeCoins(int n){
        long m = (long)n;
        return (sqrt(8*m+1)-1)/2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of coins: ");
        int n = sc.nextInt();
        
        System.out.print("The ccompletely filled row with coin is "+arrangeCoins(n));
    }
}
