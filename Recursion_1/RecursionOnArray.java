
import java.util.Scanner;

public class RecursionOnArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int n = sc.nextInt();
        System.out.print("Enter eleemnt of array: ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("array element is : ");
        recPrint(arr,0);
    }
    // public static void recPrint(int[] arr,int idx){ //this print first to last
    //     if(idx == arr.length) return;
    //     System.out.print(arr[idx]+" ");
    //     recPrint(arr,idx+1);
    // }
    public static void recPrint(int[] arr,int idx){
        if(idx == arr.length) return;   //this print last to first
        recPrint(arr,idx+1);
        System.out.print(arr[idx]+" ");
    }
}
