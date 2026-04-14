
// import java.util.ArrayList;
// import java.util.Scanner;

// public class UnionOfArrayList {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter size of array first: ");
//         int m = sc.nextInt();

//         System.out.print("Enter element of 1st array in sorted order: ");
//         int[] arr = new int[m];

//         for(int i=0; i<m; i++){
//             arr[i] = sc.nextInt();
//         }

//         System.out.print("Enter size of array second: ");
//         int n = sc.nextInt();

//         System.out.print("Enter element of 2nd array in sorted order : ");
//         int[] brr = new int[n];

//         for(int i=0; i<n; i++){
//             brr[i] = sc.nextInt();
//         }

//         ArrayList<Integer> ans = new ArrayList<>();
//         int i = 0;
//         int j = 0;

//         while(i<m && j<n){
//             if(arr[i] < brr[j]){
//                 addIfNotPresent(ans , arr[i]);
//                 i++;
//             }
//             else if (arr[i] > brr[j]){
//                 addIfNotPresent(ans , arr[j]);
//                 j++;
//             }
//             else {
//                 addIfNotPresent(ans , arr[i]);
//                 i++;
//                 j++;
//             }
//         }
//         while(i<m){
//             addIfNotPresent(ans , arr[i]);
//             i++;
//         }
//         while(j<n){
//             addIfNotPresent(ans , arr[j]);
//             j++;
//         }
//         //Collections.sort(ans);

//         System.out.println(ans);
//     }

//     private static void addIfNotPresent(ArrayList<Integer> ans, int i) {
//         /// TODO Auto-generated method stub
//         throw new UnsupportedOperationException("Unimplemented method 'addIfNotPresent'");
//     }
// }
