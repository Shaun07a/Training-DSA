import java.util.Scanner;

public class smallerEqualArrayElement {

    public static int smallerEqual(int[] A, int B) {
        int low = 0;
        int high = A.length - 1;
        int ans = A.length;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (A[mid] <= B) {
                low = mid + 1;
            } else {
                ans = mid;
                high = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size of array
        int N = sc.nextInt();

        // Input sorted array
        int[] A = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }

        // Input B
        int B = sc.nextInt();

        // Print answer
        System.out.println(smallerEqual(A, B));

        sc.close();
    }
}