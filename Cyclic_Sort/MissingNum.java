
import java.util.Scanner;

public class MissingNum{
    public static void main(String[] args) {               //when numbers from 1 to n
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter size of an array : ");
        int n = sc.nextInt();
        System.out.print("Enter elements of an array : ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Missing Element is : "+cyclic(arr));
        
    }

    public static int cyclic(int[] arr){
        int n = arr.length + 1;
        int i=0;
        while(i<arr.length){
            if(arr[i] == i+1 || arr[i] == n) i++;
            else{
                int idx = arr[i]-1;
                int temp = arr[idx];
                arr[idx] = arr[i];
                arr[i] = temp;
            }
        }
        for(int j=0;j<arr.length;j++){
            if(arr[j] != j+1) return j+1;
        }
        return n;
    }
}