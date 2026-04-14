
import java.util.Scanner;

public class KthSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of the array: ");
        int n = sc.nextInt();

        System.out.print("Enter all element of Array: ");
        int [] arr= new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter valueth of smallest number: ");
        int k = sc.nextInt();
        //int x=0;
        for(int i=0;i<k;i++){
            int min = Integer.MAX_VALUE;
            int mindx=-1;
            for(int j=i; j<n; j++){
                if(arr[j] < min){
                    min = arr[j];
                    mindx=j;
                    //x++;
                }
            }
            int temp=arr[i];
            arr[i] = arr[mindx];
            arr[mindx] = temp;
            

        }
        System.out.print("The Kth smallest number is : ");
        for(int i=0; i<n ; i++){
            if(arr[k-1] != arr[k-2]){
                System.out.print(arr[k-1]);
            }
            k++;
        }
        
    }
}
