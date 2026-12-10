import java.util.HashMap;

public class MostFrencyElement {
    public static int mostFrequentElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxCount = 0;
        int ans = Integer.MAX_VALUE;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (int key : map.keySet()) {
            int count = map.get(key);

            if (count > maxCount) {
                maxCount = count;
                ans = key;
            } else if (count == maxCount) {
                ans = Math.min(ans, key);
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {4, 4, 5, 5, 6};

        int result = mostFrequentElement(nums);

        System.out.println("Most Frequent Element: " + result);
    }
}
