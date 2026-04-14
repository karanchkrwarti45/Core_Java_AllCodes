
import java.util.ArrayList;

public class BasicArrayList1 {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(10);
        arr.add(20);
        arr.add(30);

        System.out.println(arr.get(1));  // Access Specific Index

        arr.set(1,200); //for replace element

        System.out.println(arr); // for print array

        int n = arr.size(); // for size of arraylist

        for(int i =0; i<n; i++){  // this is also for print
            System.out.print(arr.get(i)+ " ");
        }
        for(int ele : arr){   // print by forEach Loop
            System.out.print(ele+" ");
        }
        arr.add(40);  // automatically add after nth index

        arr.add(2,300); // add lement before given index

        arr.remove(arr.size() - 1); // remove last element


       // Collections.reverse(arr);  //for reverse aray

        int i = 0,j = arr.size()-1;
        while(i<j){
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
        }
        System.out.println(arr);
    }
}
