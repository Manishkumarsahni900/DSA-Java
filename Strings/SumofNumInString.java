package Strings;

public class SumofNumInString {
    public static int sumOfNumbers(String s) {
        int sum = 0;
        int num = 0;

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                num = num * 10 + (ch - '0');
            }
            else{
                sum = sum + num;
                num = 0;
            }
        }
        sum = sum + num;
        return sum;
    }

    public static void main(String[] args) {
        String s = "1xyz23";
        int result = sumOfNumbers(s);
        System.out.println("Sum: " + result);
    }
}
