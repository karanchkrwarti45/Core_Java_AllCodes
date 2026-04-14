
import java.util.Scanner;

public class SumOfAllSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //73458  2834 2435
        System.out.print("Enter string : ");
        String s = sc.nextLine();
        int x = sumSubstring(s);
        System.out.println(x);
    }
    public static int sumSubstring(String s){
        int n = s.length();
        int sum =0;
        for(int i=0; i<n;i++){
            for(int j=i;j<n;j++){
                String sub = s.substring(i,j+1);
                sum+=Integer.parseInt(sub);
            }
        }
        return sum;
    }
}
