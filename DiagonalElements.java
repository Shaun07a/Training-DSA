import java.util.Scanner;

public class DiagonalElements {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        // Input matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Diagonals starting from first column
        for (int i = 0; i < rows; i++) {

            int r = i;
            int c = 0;

            while (r >= 0 && c < cols) {
                System.out.print(arr[r][c] + " ");
                r--;
                c++;
            }

            System.out.println();
        }

        // Diagonals starting from bottom row
        for (int j = 1; j < cols; j++) {

            int r = rows - 1;
            int c = j;

            while (r >= 0 && c < cols) {
                System.out.print(arr[r][c] + " ");
                r--;
                c++;
            }

            System.out.println();
        }

        sc.close();
    }
}