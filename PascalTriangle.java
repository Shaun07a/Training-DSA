// import java.util.Scanner;

// public class PascalTriangle {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         int[][] arr = new int[n][n];

//         for (int i = 0; i < n; i++) {

//             for (int j = 0; j <= i; j++) {

//                 if (j == 0 || j == i)
//                     arr[i][j] = 1;
//                 else
//                     arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];

//                 System.out.print(arr[i][j] + " ");
//             }

//             System.out.println();
//         }

//         sc.close();
//     }
// }


// import java.util.Scanner;

// public class PascalTriangle {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         for (int i = 0; i < n; i++) {

//             int num = 1;

//             for (int j = 0; j <= i; j++) {

//                 System.out.print(num + " ");

//                 num = num * (i - j) / (j + 1);
//             }

//             System.out.println();
//         }

//         sc.close();
//     }
// }

import java.util.Scanner;

public class PascalTriangle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {

            // Print leading spaces
            for (int s = 0; s < n - i - 1; s++) {
                System.out.print(" ");
            }

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i)
                    arr[i][j] = 1;
                else
                    arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];

                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}