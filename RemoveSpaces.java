import java.util.Scanner;

public class RemoveSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        char[] s = str.toCharArray();

        int j = 0;

        // Copy only non-space characters
        for (int i = 0; i < s.length; i++) {
            if (s[i] != ' ') {
                s[j] = s[i];
                j++;
            }
        }

        // Print the modified character array
        for (int i = 0; i < j; i++) {
            System.out.print(s[i]);
        }
    }
}