import java.util.*;

public class MinimumSumArray {

    public static int minimumSum(int[] arr) {
        Arrays.sort(arr);

        StringBuilder num1 = new StringBuilder();
        StringBuilder num2 = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0)
                num1.append(arr[i]);
            else
                num2.append(arr[i]);
        }

        int n1 = num1.length() == 0 ? 0 : Integer.parseInt(num1.toString());
        int n2 = num2.length() == 0 ? 0 : Integer.parseInt(num2.toString());

        return n1 + n2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(minimumSum(arr));

        sc.close();
    }
}