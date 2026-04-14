
//import java.util.Scanner;

public class intToString {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        //int n = sc.nextInt();
        // String s = "";  // empty string
        // s+=n;
        // System.out.println(s);  //

        // String s = Integer.toString(n);
        // System.out.println(s);

        // String s = "";
        // s+=n;
        // System.out.println(s.length());  // this used to calculate the number of digits of number

        // String str = "5465421";
        // int n = Integer.parseInt(str);   //used to treat a string as a number
        // System.out.println(n+1);  

        String s = "Karan";
        char[] arr = s.toCharArray() ;   //string to char array
        for (char ch  : arr) {
            System.out.println(ch);
        }
    }
}