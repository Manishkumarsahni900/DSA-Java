package Strings;

import java.util.HashSet;

public class SecondMaxInString {
    public static int secondHighest(String s) {
        HashSet<Character> set = new HashSet<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                set.add(ch);
            }
        }
        int max = -1;
        int secondMax = -1;

        for(int key : set){
            int digit = key - '0';
            if(digit > max){
                secondMax = max;
                max = digit;
            }else if(digit > secondMax){
                secondMax = digit;
            }
        }
        return secondMax;
    }
    public static void main(String args[]){
        String str = "abcd12321abd";
        System.out.println(secondHighest(str));
    }
}
