
import java.util.Scanner;


public class Power{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A value of a: ");
        int a = sc.nextInt();

        System.out.print("Enter A value of b: ");
        int b = sc.nextInt();

        int pow =1;

        if(a==0 && b==0){
            System.out.println("Solution is :0");
        }
        else{
            for(int i=1; i<=b ; i++){
                pow*=a;
            }
            System.out.println("solution is : "+pow);
        }
    }
}