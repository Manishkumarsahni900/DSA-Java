package Strings;

import java.util.HashSet;
import java.util.Set;

public class RemoveCommonCharacter {
    public static String removeCommonCharacters(String str1, String str2) {
        Set<Character> set = new HashSet<>();
        String ans = "";

        for (int i = 0; i < str2.length(); i++) {
            char ch = str2.charAt(i);
            set.add(ch);
        }

        for (int i = 0; i < str1.length(); i++) {
            char ch = str1.charAt(i);

            if (!set.contains(ch)) {
                ans = ans + ch;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        String str1 = "abcdef";
        String str2 = "cefz";

        String result = removeCommonCharacters(str1, str2);

        System.out.println(result);
    }
}
