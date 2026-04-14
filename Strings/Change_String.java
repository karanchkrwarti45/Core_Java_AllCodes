
import java.util.Scanner;

public class Change_String{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String : ");
        // like = aaBd abCD AbcD or some else
        String s = sc.nextLine();
        char first = s.charAt(0);
        if(Character.isUpperCase(first))   s=s.toUpperCase();
        else s=s.toLowerCase();
        System.out.println(s);
        
    }
}