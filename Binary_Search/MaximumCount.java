import java.util.Scanner;

public class MaximumCount {

    public static int maxCount(int arr[]) {
        int n = arr.length;

        // Count negatives
        int low = 0, high = n - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] < 0) {   // element is negative
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        int negCount = low; // index of first non-negative

        // Count positives
        low = 0;
        high = n - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] > 0) {   // element is positive
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        int posCount = n - low; // elements after last zero

        return Math.max(negCount, posCount);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter all elements of array: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("max count is : " + maxCount(arr));
    }
}
