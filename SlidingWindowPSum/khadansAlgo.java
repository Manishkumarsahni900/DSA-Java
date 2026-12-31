package SlidingWindowPSum;

public class khadansAlgo {
    public static int maxSubArray(int[] nums) {
        int cs = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            cs += nums[i];
            maxSum = Math.max(maxSum, cs);

            if(cs < 0){
                cs = 0;
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {

        int nums[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int result = maxSubArray(nums);

        System.out.println("Maximum Subarray Sum: " + result);
    }
}
