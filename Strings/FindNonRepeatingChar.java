package Strings;

import java.util.HashMap;

public class FindNonRepeatingChar {
    public static String findNonRepeatingCharacters(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        String ans = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (map.get(ch) == 1) {
                if (!ans.isEmpty()) {
                    ans += ",";
                }
                ans += ch;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        String s = "programming";
        String result = findNonRepeatingCharacters(s);
        System.out.println(result);
    }
}
