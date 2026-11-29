public class SingleNumber {

    public static int singleNumber(int[] nums) {
        int ans = 0;
        for(int num : nums) {
            ans = ans ^ num;
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {2, 3, 5, 3, 2};
        int result = singleNumber(nums);
        System.out.println(result);
    }
}