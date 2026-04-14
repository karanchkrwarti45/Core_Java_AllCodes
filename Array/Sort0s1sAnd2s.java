import java.util.Scanner;

public class Sort0s1sAnd2s {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of arrray: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the all elemnets of arrays And Element should be only 0s,1s and 2s-: ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int numOfZeros = 0;
        int numOfOnes = 0;

        for(int i=0; i<n ; i++){
            if(arr[i] == 0){
                numOfZeros++;
            }
            else if(arr[i] == 1){
                numOfOnes++;
            }
        }
        for(int i=0; i<numOfZeros; i++){
            arr[i] = 0;
        }
        for(int i=numOfZeros; i<numOfOnes; i++){
            arr[i] = 1;
        }
        for(int i=numOfOnes; i<n; i++){
            arr[i] = 2;
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
