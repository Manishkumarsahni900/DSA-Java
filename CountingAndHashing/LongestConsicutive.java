import java.util.HashSet;
import java.util.Set;

public class LongestConsicutive {
    public static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int max = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int count = 1;
                int curr = num;

                while (set.contains(curr + 1)) {
                    count++;
                    curr++;
                }
                max = Math.max(max, count);
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};// 1 2 3 4 = 4(Sequence)
        int result = longestConsecutive(nums);
        System.out.println("Longest Consecutive Sequence: " + result);
    }
}
