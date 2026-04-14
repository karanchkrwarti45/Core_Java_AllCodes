
import java.util.Scanner;

public class SquareRoot {

    public static int sqrt(int num){
        int low=1;
        int high = num,mid = 0;
        while(low<=high){
            mid=(low+high)/2;
            if(mid*mid == num)  return mid;
            else if (mid*mid > num ) high = mid -1;
            else low = mid +1;
        }
        return high;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number whose square root to be find: ");
        int num = sc.nextInt();

        System.out.print("Possible sqrt is : "+sqrt(num));
        // int low=1;
        // int high=num;
        // while(low<=high){
        //     int mid = (low+high)/2;

        //     if(mid * mid == num){
        //         System.out.print("Square root is : "+mid);
        //         break;
        //     }
        //     else if(mid*mid > num){
        //         high = mid -1;
        //     }
        //     else{
        //         low = mid+1;
        //     }
        // }
        // System.out.print("The possible square root of "+num+" is : "+high);
    }
}
// class Solution {
//     public int mySqrt(int n) {
//         if(n==0) return 0;
//         int lo=1,high=n;
//         while(lo<=high){
//             int mid=lo+(high-lo)/2;
//             if(mid == n/mid) return mid;
//             else if (mid > n/mid) high = mid-1;
//             else lo = mid+1;
//         }
//         return high;
//     }
// }