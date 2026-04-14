import java.util.Scanner;

public class Segregate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of arrays which only 0 and 1: ");
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        Segragation(arr);
    }
    public static void Segragation(int[] arr){
        int x = arr.length;
        int i=0;
        int j= x-1;

        while(i<j){
            if(arr[i] == 0){
                i++;
            }
            else if(arr[j] == 1){
                j--;
            }
            else if(arr[i] == 1 && arr[j] == 0){
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }
        }
        for(int k=0; k<x; k++){
            System.out.print(arr[k] + " ");
        }
    }
}