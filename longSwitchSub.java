import java.util.Scanner;

public class longSwitchSub {

    public static int longestSwitchingSubarray(int[] arr) {
        int n = arr.length;

        if (n == 0) return 0;
        if (n == 1) return 1;

        int curr = 2;
        int maxLen = 2;

        for (int i = 2; i < n; i++) {
            if (arr[i] == arr[i - 2]) {
                curr++;
            } else {
                curr = 2;
            }

            maxLen = Math.max(maxLen, curr);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size of array
        int n = sc.nextInt();

        // Input array
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Output
        System.out.println(longestSwitchingSubarray(arr));

        sc.close();
    }
}
