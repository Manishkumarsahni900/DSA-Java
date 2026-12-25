package Sorting;

public class mysqrt {
    public static int floorSqrt(int n) {
        int st = 1;
        int end = n;
        int ans = 0;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if ((long) mid * mid == n) {
                return mid;
            } else if ((long) mid * mid < n) {
                ans = mid;
                st = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int n = 28;

        int result = floorSqrt(n);

        System.out.println("Floor Square Root: " + result);
    }
}
