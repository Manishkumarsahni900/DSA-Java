public class CountSetBit{
    public static int countSetBits(int n) {
        int count = 0;

        while(n > 0) {
            int rem = n % 2;
            if(rem == 1) {
                count++;
            }
            n /= 2;
        }
        return count;
    }
    public static void main(String[] args) {
        int n = 13;// 1011 = 1 is 3 
        int result = countSetBits(n);
        System.out.println(result);
    }
}