
import java.util.Scanner;

public class Studentintro {

    public static void intro(String name,int age,int class1,char ch){
        System.out.println("Name = "+name+" and age is "+age+" and this is in class "+class1+"th and he get grade "+ch);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        String str = "Karan";

        System.out.print("Enter Student Age: ");
        int age = sc.nextInt();

        System.out.print("Enetr Student Class: ");
        int class1 = sc.nextInt();

        char ch = 'A';

        intro(str,age,class1,ch);

    }
}
