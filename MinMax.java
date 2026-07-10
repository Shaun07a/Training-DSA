import java.util.Scanner;

public class MinMax {

    public static void findMinMax(int[] arr) {
        int n = arr.length;
        int min, max;
        int i;

        // If number of elements is even
        if (n % 2 == 0) {
            if (arr[0] < arr[1]) {
                min = arr[0];
                max = arr[1];
            } else {
                min = arr[1];
                max = arr[0];
            }
            i = 2;
        }
        // If number of elements is odd
        else {
            min = max = arr[0];
            i = 1;
        }

        // Process elements in pairs
        while (i < n - 1) {
            int small, large;

            if (arr[i] < arr[i + 1]) {
                small = arr[i];
                large = arr[i + 1];
            } else {
                small = arr[i + 1];
                large = arr[i];
            }

            if (small < min)
                min = small;

            if (large > max)
                max = large;

            i += 2;
        }

        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of elements
        int n = sc.nextInt();

        // Input array
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        findMinMax(arr);

        sc.close();
    }
}