import java.util.*;

public class HighestRepeatedWord {

    public static String findWord(String str) {

        String[] words = str.split(" ");

        String result = "";
        int maxRepeat = 1;   // 1 means no repeated letters yet

        for (String word : words) {

            int[] freq = new int[26];

            for (char ch : word.toLowerCase().toCharArray()) {
                if (Character.isLetter(ch)) {
                    freq[ch - 'a']++;
                }
            }

            int currentMax = 0;

            for (int count : freq) {
                currentMax = Math.max(currentMax, count);
            }

            if (currentMax > maxRepeat) {
                maxRepeat = currentMax;
                result = word;
            }
        }

        if (maxRepeat == 1)
            return "-1";

        return result;
    }

    public static void main(String[] args) {

        String str = "I love programming because it is awesome";

        System.out.println(findWord(str));
    }
}