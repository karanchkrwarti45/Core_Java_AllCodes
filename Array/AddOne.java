import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class AddOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of Array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array : ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Array Elements Here and element should be unit number");
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        ArrayList<Integer> ans = new ArrayList<>();

        int carry = 1;

        for(int i= n-1; i>=0; i--){

            if(arr[i] + carry <=9){
                ans.add(arr[i] + carry);
                carry = 0;
            }
            else{
                ans.add(0);
                carry = 1;
            }
        }
        
        if(carry ==1)  ans.add(1);

        Collections.reverse(ans);
        System.out.println("After Add 1 in Array");
        System.out.print(ans);
    }
}