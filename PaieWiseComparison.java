import java.util.Scanner;

public class PaieWiseComparison {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max, min;
        int i;

        // If number of elements is even
        if (n % 2 == 0) {
            if (arr[0] > arr[1]) {
                max = arr[0];
                min = arr[1];
            } else {
                max = arr[1];
                min = arr[0];
            }
            i = 2;
        }
        // If number of elements is odd
        else {
            max = arr[0];
            min = arr[0];
            i = 1;
        }

        // Process remaining elements in pairs
        while (i < n - 1) {

            int larger, smaller;

            if (arr[i] > arr[i + 1]) {
                larger = arr[i];
                smaller = arr[i + 1];
            } else {
                larger = arr[i + 1];
                smaller = arr[i];
            }

            if (larger > max)
                max = larger;

            if (smaller < min)
                min = smaller;

            i += 2;
        }

        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);

        sc.close();
    }
}