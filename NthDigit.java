import java.util.Scanner;

public class NthDigit {

    public static int findNthDigit(int n) {

        int digits = 1;
        long count = 9;
        long start = 1;

        // Find the group containing the nth digit
        while (n > digits * count) {
            n -= digits * count;
            digits++;
            count *= 10;
            start *= 10;
        }

        // Find the actual number
        long number = start + (n - 1) / digits;

        // Find the digit within that number
        String str = Long.toString(number);

        return str.charAt((n - 1) % digits) - '0';
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(findNthDigit(n));

        sc.close();
    }
}