package Strings;

import java.util.HashMap;
public class MaxOccurringChar {
    public static char maxOccurringChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int max = 0;
        char ans = 'z';
        for (char key : map.keySet()) {
            int count = map.get(key);

            if (count > max) {
                max = count;
                ans = key;
            }
            else if (count == max && key < ans) {
                ans = key;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String s = "takeuforward";
        char result = maxOccurringChar(s);
        System.out.println("Maximum Occurring Character: " + result);
    }
}
