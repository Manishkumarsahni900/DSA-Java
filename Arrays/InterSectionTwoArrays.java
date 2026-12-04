import java.util.Arrays;
import java.util.HashMap;

public class InterSectionTwoArrays {
    public static int[] intersectionArray(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        HashMap<Integer, Integer> map2 = new HashMap<>();

        for (int num : nums1) {
            map1.put(num, map1.getOrDefault(num, 0) + 1);
        }
        for (int num : nums2) {
            map2.put(num, map2.getOrDefault(num, 0) + 1);
        }
        int ans[] = new int[Math.min(nums1.length, nums2.length)];
        int k = 0;
        for (int num : map1.keySet()) {
            if (map2.containsKey(num)) {
                int count = Math.min(map1.get(num), map2.get(num));
                for (int i = 0; i < count; i++) {
                    ans[k++] = num;
                }
            }
        }
        return Arrays.copyOf(ans, k);
    }
    public static void main(String[] args) {
        int nums1[] = {1, 2, 2, 3, 4};
        int nums2[] = {2, 2, 3, 5};
        int result[] = intersectionArray(nums1, nums2);
        System.out.println(Arrays.toString(result));
    }
}
