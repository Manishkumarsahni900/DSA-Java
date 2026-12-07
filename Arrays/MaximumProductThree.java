import java.util.Arrays;

public class MaximumProductThree {
     public static int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        int ans1 = nums[n - 1] * nums[n - 2] * nums[n - 3];
        int ans2 = nums[0] * nums[1] * nums[n - 1];

        return Math.max(ans1, ans2);
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 4};
        System.out.println(maximumProduct(nums));
    }
}
