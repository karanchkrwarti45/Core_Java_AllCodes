
//import java.util.Scanner;


public class StudentInfo{
    public static class Student{
        String name;
        int rNum;
        double cgpa;

        void print(){
            System.out.println("Name = "+name);
            System.out.println("Roll Number : "+rNum);
            System.out.println("CgPa marks : "+cgpa);
        }
    }
    public static void main(String[] args) {
        //Scanner  sc = new Scanner(System.in);
        
        Student s1 = new Student();
        s1.name = "Karan";
        s1.rNum = 80;
        s1.cgpa = 9.05;

        Student s2 = new Student();
        
        s2.name = "Anuj";
        s2.rNum =1023;
        s2.cgpa = 8.59;

        s1.print();
        System.out.println();
        s2.print();

    }
}