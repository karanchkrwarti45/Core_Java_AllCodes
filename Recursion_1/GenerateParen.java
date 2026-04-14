
import java.util.*;

public class GenerateParen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input value of n : ");
        int n = sc.nextInt();
        System.out.println(generateParentheses(n));
    }
    public static List<String> generateParentheses(int n){
        List<String> list = new ArrayList<>();
        generate(n,0,0,"",list);
        return list;
    }
    public static void generate(int n,int l,int r,String s,List<String> list){
        if(r == n){
            list.add(s);
        }
        if(l < n) generate(n,l+1,r,s+"(",list);
        if(r < l) generate(n,l,r+1,s+")",list);
    }
}
