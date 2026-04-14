import java.util.ArrayList;
import java.util.Scanner;

public class LastTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array in sorted form: ");
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value to be searched: ");
        int target = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        int lastIdx = -1;
        int low = 0;
        int high = n - 1;

        // Binary search to find last occurrence
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(arr[mid] < target){
                low = mid + 1;
            } else if(arr[mid] > target){
                high = mid - 1;
            } else {
                lastIdx = mid;
                low = mid + 1; // move right to find last occurrence
            }
        }

        if(lastIdx == -1){
            System.out.println("Element does not exist in this array.");
        } else {
            // Add last occurrence
            list.add(lastIdx);
            // Add second last occurrence if exists
            if(lastIdx - 1 >= 0 && arr[lastIdx - 1] == target){
                list.add(lastIdx - 1);
            }
            System.out.println(list);
        }
    }
}
