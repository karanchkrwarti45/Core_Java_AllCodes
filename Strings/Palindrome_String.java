
import java.util.Scanner;

public class Palindrome_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name or sentense: ");
        String str = sc.nextLine();
        System.out.println(findPalindrome(str));
    }
    public static boolean findPalindrome(String str){
        int i=0,j=str.length()-1;
        while(i<j){
            if(str.charAt(i) == str.charAt(j)){
                i++;
                j--;
            }
            else return false;
        }
        return true;
    }
}
