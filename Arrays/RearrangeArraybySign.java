import java.util.Arrays;

public class RearrangeArraybySign {
    public static int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int nega[] = new int[n / 2];
        int posi[] = new int[n / 2];
        int i = 0, j = 0;
        for (int num : nums) {
            if (num < 0) {
                nega[i++] = num;
            } else {
                posi[j++] = num;
            }
        }

        int p = 0, g = 0;

        for (int k = 0; k < n; k += 2) {
            nums[k] = posi[p++];
            nums[k + 1] = nega[g++];
        }

        return nums;
    }

    public static void main(String[] args) {
        int nums[] = {3, 1, -2, -5, 2, -4};

        int result[] = rearrangeArray(nums);

        System.out.println(Arrays.toString(result));
    }
}
