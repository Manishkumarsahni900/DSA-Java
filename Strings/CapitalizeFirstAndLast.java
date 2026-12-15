package Strings;

public class CapitalizeFirstAndLast {
    public static String capitalizeFirstLast(String s) {
        String words[] = s.split(" ");
        String ans = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (word.length() == 1) {
                word = word.toUpperCase();
            } else {
                word = Character.toUpperCase(word.charAt(0))
                        + word.substring(1, word.length() - 1)
                        + Character.toUpperCase(word.charAt(word.length() - 1));
            }
            ans = ans + word;
            if (i < words.length - 1) {
                ans = ans + " ";
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        String s = "take u forward is awesome";

        String result = capitalizeFirstLast(s);

        System.out.println(result);
    }
}
