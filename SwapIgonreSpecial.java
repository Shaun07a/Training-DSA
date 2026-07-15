import java.util.Scanner;

public class SwapIgonreSpecial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        char[] s = str.toCharArray();

        int left = 0;
        int right = s.length - 1;

        while (left < right) {

            if (!Character.isLetter(s[left])) {
                left++;
            }
            else if (!Character.isLetter(s[right])) {
                right--;
            }
            else {
                char temp = s[left];
                s[left] = s[right];
                s[right] = temp;

                left++;
                right--;
            }
        }

        System.out.println(new String(s));
    }
}