public class minBitsFlip {

    public static int minBitFlip(int start, int goal) {
        int xor = start ^ goal;

        return Integer.bitCount(xor);
    }

    public static void main(String[] args) {
        int start = 10;
        int goal = 7;
         //  1010
         //^ 0111
        //-------
          // 1101
        int result = minBitFlip(start, goal);

        System.out.println(result);
    }
}