package Strings;
public class CountVowelsConsoSpace {
    public static int[] countVowelsConsonantsSpaces(String str) {
        int vowels = 0;
        int Consonents = 0;
        int space = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                vowels++;
            } else if (ch == ' ') {
                space++;
            } else {
                Consonents++;
            }
        }

        int ans[] = new int[3];
        ans[0] = vowels;
        ans[1] = Consonents;
        ans[2] = space;

        return ans;
    }

    public static void main(String[] args) {
        String str = "Hello World";

        int ans[] = countVowelsConsonantsSpaces(str);

        System.out.println("Vowels: " + ans[0]);
        System.out.println("Consonants: " + ans[1]);
        System.out.println("Spaces: " + ans[2]);
    }
}
