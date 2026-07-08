public class AlternateWordReverse {

    public static String reverseAlternateWords(String sentence) {

        String[] words = sentence.split(" ");

        // Reverse every alternate word starting from the first
        for (int i = 0; i < words.length; i += 2) {
            words[i] = new StringBuilder(words[i]).reverse().toString();
        }

        return String.join(" ", words);
    }

    public static void main(String[] args) {

        String str = "I love programming very much";

        System.out.println(reverseAlternateWords(str));
    }
}
