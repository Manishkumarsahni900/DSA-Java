import java.util.ArrayList;
import java.util.List;
public class LeadersInArray {
    public static boolean check(int k, int nums[]) {
        int large = nums[k];
        for (int i = k + 1; i < nums.length; i++) {
            if (large < nums[i]) {
                return false;
            }
        }
        return true;
    }

    public static List<Integer> leaders(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (check(i, nums)) {
                ans.add(nums[i]);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {10, 22, 12, 3, 0, 6};

        List<Integer> result = leaders(nums);

        System.out.println(result);
    }
}
