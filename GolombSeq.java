import java.util.Scanner;

public class GolombSeq {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] G = new int[n + 2];
        G[1] = 1;

        for (int i = 2; i <= n; i++) {
            G[i] = 1 + G[i - G[G[i - 1]]];
        }

        for (int i = 1; i <= n; i++) {
            System.out.print(G[i] + " ");
        }
    }
}