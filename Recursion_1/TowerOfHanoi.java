
import java.util.Scanner;

public class TowerOfHanoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of disk : ");
        int n = sc.nextInt();
        hanoiTower(n,'A','B','C');
    }

    public static void hanoiTower(int n, char a, char b, char c) {
        if (n==0) return;
        hanoiTower(n-1,a,c,b); //n-1 disks from A to B via C
        System.out.println(a+" -> "+c);//largest disk from A to C
        hanoiTower(n-1,b,a,c);//n-1 disks from B to C via A
    }

}
