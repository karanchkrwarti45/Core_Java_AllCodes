
import java.util.Scanner;

public class MergeTwoArray2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of Array 1: ");
        int n = sc.nextInt();

        System.out.println("Enter all elements of array 1 in sorted form: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter Size of Array 2: ");
        int m = sc.nextInt();

        System.out.println("Enter all elements of array 2 in sorted form: ");
        int[] brr = new int[m];

        for(int i=0; i<m; i++){
            brr[i] = sc.nextInt();
        }

        int[] crr = new int[n+m];

        merge(crr,arr,brr);
        
        for( int ele : crr){
            System.out.print(ele+" ");
        }
    }

    public static void merge(int[] crr,int[] arr,int[] brr){

        int i=arr.length-1,j=brr.length-1,k=crr.length-1;
        while(i >= 0 && j >= 0){

            if(arr[i] > brr[j]){
                crr[k--] = arr[i--];
            }
            else{
                crr[k--] = brr[j--];
            }
        }
        while(i >= 0){
            crr[k--] = arr[i--];
        }
        while(j >= 0){
            crr[k--] = brr[j--];
        }
    }
}
