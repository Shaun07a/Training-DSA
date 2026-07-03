import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Number of packets
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Chocolate packets
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Number of students
        int m = sc.nextInt();

        if (m > n) {
            System.out.println("Invalid Input");
            return;
        }

        // Step 1: Sort the array
        Arrays.sort(arr);

        // Step 2: Sliding Window
        int minDiff = Integer.MAX_VALUE;

        for (int i = 0; i <= n - m; i++) {

            int diff = arr[i + m - 1] - arr[i];

            if (diff < minDiff) {
                minDiff = diff;
            }
        }

        System.out.println(minDiff);

        sc.close();
    }
}
