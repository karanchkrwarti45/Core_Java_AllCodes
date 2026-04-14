
import java.util.ArrayList;

public class ArrayLists_in_2d {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(12); a.add(34); a.add(56); a.add(5);
        ArrayList<Integer> b = new ArrayList<>();
        b.add(2); b.add(3); b.add(5); b.add(0);
        ArrayList<Integer> c = new ArrayList<>();
        c.add(13); c.add(4);

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        arr.add(a);
        arr.add(b);
        arr.add(c);
        //System.out.println(arr);

        //second way or matrix way
        // for(int i=0;i<arr.size();i++){
        //     for(int j=0;j<arr.get(i).size();j++){
        //         System.out.print(arr.get(i).get(j)+" ");
        //     }
        //     System.out.println();
        // }
        for(ArrayList<Integer> list : arr){
            for(int ele : list){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
