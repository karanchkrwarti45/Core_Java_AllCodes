
import java.util.Scanner;

public class BubbleSort{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n=sc.nextInt();

        System.out.print("Enter element of array : ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        for(int i=0; i<n-1; i++){
            boolean isSorted = true;
            // for(int j=0;j<n-1;j++){
            //     if(arr[j] > arr[j+1]){
            //         isSorted = false;
            //         break;
            //     }
            // }
            // if(isSorted == true){
            //     break;
            // }
            for(int j=0; j<n-1-i; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    isSorted = false;
                }
            }
            if (isSorted == true){
                break;
            }
        }
        System.out.print("Sorted array is : ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}

//time complexity  for  best case = O(n)
                        // avg case = O(n^2)
                        // worst case = O(n^2)