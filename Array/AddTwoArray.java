import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class AddTwoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of Array 1: ");
        int n = sc.nextInt();

        System.out.println("Enter all elements of array 1 and element should be unit number: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter Size of Array 2: ");
        int m = sc.nextInt();

        System.out.println("Enter all elements of array 2 and element should be unit number: ");
        int[] brr = new int[m];

        for(int i=0; i<m; i++){
            brr[i] = sc.nextInt();
        }

        ArrayList<Integer> addTwo = new ArrayList<>();

        int i=arr.length-1;
        int j=brr.length-1;
        
        int carry = 0;
        while(i>=0 || j>=0){
            int x=0,sum;
            int y=0;
            if(i>=0){
                x=arr[i];
            }
            if(j>=0){
                y=brr[j];
            }
            sum =  x+y+carry;
            if(sum >= 10){
                carry=1;
                addTwo.add(sum % 10);
            }
            else{
                carry =0;
                addTwo.add(sum);
            }
            i--;
            j--;
        }

        if(carry == 1)  addTwo.add(1);
        Collections.reverse(addTwo);

        System.out.println(addTwo);
        
    }
    
}
