
import java.util.Scanner;

public class CompareString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter string 1 : ");
        String a = sc.nextLine();
        System.out.print("enter string 2 : ");
        String b = sc.nextLine();
        System.out.println(compareTo(a,b));
    }
    public static int compareTo(String a , String b){
        int i=0,j=0;
        while(i<a.length() && j<b.length()){
            if(a.charAt(i) != b.charAt(j))  return (int) a.charAt(i) - b.charAt(j);
            i++;
            j++;
        }
        return a.length()-b.length();
    }
}
