import java.util.Scanner;

public class StringCompression {

    public static String compress(String str) {

        StringBuilder ans = new StringBuilder();

        int count = 1;

        for (int i = 0; i < str.length(); i++) {

            if (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {

                ans.append(str.charAt(i));

                if (count > 1)
                    ans.append(count);

                count = 1;
            }
        }

        return ans.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        System.out.println(compress(str));

        sc.close();
    }
}