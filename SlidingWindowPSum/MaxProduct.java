package SlidingWindowPSum;

public class MaxProduct {
    public static int maxProduct(int[] nums) {
        int minPro = nums[0];
        int maxPro = nums[0];
        int ans = nums[0];
        for(int i = 1; i < nums.length; i++){
            int num = nums[i];
            if(num < 0){
                int temp = maxPro;
                maxPro = minPro;
                minPro = temp;
            }
            maxPro = Math.max(maxPro * num, num);
            minPro = Math.min(num, minPro * num);

            ans = Math.max(ans, maxPro);
        }
        return ans;
    }
    public static void main(String args[]){
        int arr[] = {2, 3, -2, 4};
        int ans = maxProduct(arr);
        System.out.println(ans);
    }
}
