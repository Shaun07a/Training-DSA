import java.util.*;

public class permuteTwoArrays {

    public static String canPermute(int[] A, int[] B, int k) {
        Arrays.sort(A);
        Arrays.sort(B);

        int n = A.length;

        for (int i = 0; i < n; i++) {
            if (A[i] + B[n - 1 - i] < k) {
                return "No";
            }
        }

        return "Yes";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] A = new int[n];
        int[] B = new int[n];

        // Input first array
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }

        // Input second array
        for (int i = 0; i < n; i++) {
            B[i] = sc.nextInt();
        }

        System.out.println(canPermute(A, B, k));

        sc.close();
    }
}