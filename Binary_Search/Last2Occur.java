
import java.util.ArrayList;
import java.util.Scanner;

public class Last2Occur {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array in sorted form: ");
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value to be searched: ");
        int target = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        int idx = -1;
        //boolean find = false;
        int low=0;
        int high = n-1;
        while(low <= high){
            int mid = (low+high)/2;
            if(arr[mid] < target){
                low = mid + 1;
            }
            else if(arr[mid] > target){
                high = mid -1;
            }
            else{
                idx = mid;
                low = mid + 1;
                //find = true;
            }
        }
        
        if(idx == -1){
            System.out.print("Element is not exist in this array.");
        }
        else{
            list.add(idx);
            if(idx - 1 >= 0 && arr[idx -1] == target){
                list.add(idx-1);
            }
        }
        System.out.print(list);
    }
}
