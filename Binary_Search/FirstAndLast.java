
import java.util.ArrayList;
import java.util.Scanner;

// public static 

public class FirstAndLast{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sie of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array in sorted order: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value to be searched: ");
        int target = sc.nextInt();

        ArrayList <Integer> list = new ArrayList<> ();
        int idx = -1;
        boolean search = false;
        int low = 0;
        int high = n-1;
        while(low <= high){
            int mid = (low + high)/2;

            if(arr[mid] > target){
                high = mid - 1;
            }
            else if(arr[mid] < target){
                low = mid + 1;
            }
            else{
                idx = mid;
                high = mid-1;
                search = true;
            }
        }

        if(search == false){
            System.out.print("Data Not Found !");
        }
        else{
            list.add(idx);
        }

        boolean search1 = false;
        int low1 = 0;
        int high1 = n-1;
        while(low1 <= high1){
            int mid2 = (low1 + high1)/2;

            if(arr[mid2] > target){
                high1 = mid2 - 1;
            }
            else if(arr[mid2] < target){
                low1 = mid2 + 1;
            }
            else{
                idx = mid2;
                low1 = mid2+1;
                search1 = true;
            }
        }

        if(search1 == false){
            System.out.print("Data Not Found !");
        }
        else{
            list.add(idx);
        }

        System.out.print(list);
    }
}