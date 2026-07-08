import java.util.Scanner;

public class TrailingZeros {

    public static int trailingZeros(int n) {
        int count = 0;

        while (n > 0) {
            n = n / 5;
            count += n;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(trailingZeros(n));

        sc.close();
    }
}