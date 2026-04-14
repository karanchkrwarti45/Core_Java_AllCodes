
import java.util.Scanner;

public class SumOfTwo {

    public static double sum(double x,double y){
        return x+y;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first Number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter Second number: ");
        double num2 = sc.nextDouble();

        System.out.println("The Sum is "+sum(num1,num2));

    }
}
