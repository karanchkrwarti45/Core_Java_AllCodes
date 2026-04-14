
import java.util.Scanner;

public class BinarySearch {
    public static int helper(int[] arr,int target,int low,int high){
        if(low>high) return -1;
        int mid = low + (high-low)/2;
        if(arr[mid] == target){
            int left = helper(arr,target,low,mid-1);    // this is for finding first occurence
            if(left != -1) return left;
            else return mid;
        }  
        else if(arr[mid] > target) return helper(arr,target,low,mid-1);
        else return helper(arr,target,mid+1,high);
    }

    public static int search(int[] arr, int target) {
        int n=arr.length;
        return helper(arr,target,0,n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of an sorted array: ");
        int n = sc.nextInt();
        System.out.print("Enter element of sorted aray: ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter target: ");
        int target = sc.nextInt();
        System.out.println("Answer is : "+search(arr,target));
//         class Solution {
//     public int helper(int[] arr,int target,int low,int high){
//         if(low>high) return -1;
//         int mid = low + (high-low)/2;
//         if(arr[mid] == target) return mid;
//         else if(arr[mid] > target) return helper(arr,target,low,mid-1);
//         else return helper(arr,target,mid+1,high);
//     }
//     public int search(int[] arr, int target) {
//     //     int low = 0;
//     //    int high = arr.length-1;
//     //    while(low <= high){
//     //     int mid = (low + high)/2;
//     //     if(arr[mid] < target){
//     //         low = mid + 1;
//     //     }
//     //     else if(arr[mid] > target){
//     //         high = mid - 1;
//     //     }
//     //     else return mid;
//     //    }
//     //    return -1;
//         int n=arr.length;
//         return helper(arr,target,0,n-1);
//     }
// }
    }
}
