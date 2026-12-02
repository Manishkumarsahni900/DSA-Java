public class LeftRotation {
    public static void rotateArray(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        rotate(nums, 0, k - 1);
        rotate(nums, k, n - 1);
        rotate(nums, 0, n - 1);
    }

    public static void rotate(int nums[], int st, int end) {
        while(st < end) {
            int temp = nums[st];
            nums[st] = nums[end];
            nums[end] = temp;
            st++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        int k = 4;
        rotateArray(nums, k);
        System.out.print("Rotated Array: ");
        for(int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
