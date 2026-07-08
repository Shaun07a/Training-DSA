public class LuckySevens {

    public static boolean lucky_sevens(int[] arr) {

        // Need at least 3 elements
        if (arr.length < 3) {
            return false;
        }

        // Check every group of 3 consecutive elements
        for (int i = 0; i <= arr.length - 3; i++) {

            int sum = arr[i] + arr[i + 1] + arr[i + 2];

            if (sum == 7) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int[] arr = {2, 1, 4, 3, 2};

        System.out.println(lucky_sevens(arr));
    }
}