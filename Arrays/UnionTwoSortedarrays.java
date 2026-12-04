import java.util.ArrayList;
import java.util.Arrays;
public class UnionTwoSortedarrays {
    public static int[] unionArray(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        ArrayList<Integer> ans = new ArrayList<>();

        int i = 0, j = 0;
        while (i < n && j < m) {
            if (nums1[i] < nums2[j]) {
                if (ans.isEmpty() || ans.get(ans.size() - 1) != nums1[i]) {
                    ans.add(nums1[i++]);
                }
            } 
            else if (nums1[i] > nums2[j]) {
                if (ans.isEmpty() || ans.get(ans.size() - 1) != nums2[j]) {
                    ans.add(nums2[j++]);
                }
            } 
            else {
                if (ans.isEmpty() || ans.get(ans.size() - 1) != nums1[i]) {
                    ans.add(nums1[i]);
                }
                i++;
                j++;
            }
        }
        while (i < n) {
            if (ans.isEmpty() || ans.get(ans.size() - 1) != nums1[i]) {
                ans.add(nums1[i++]);
            }
        }
        while (j < m) {
            if (ans.isEmpty() || ans.get(ans.size() - 1) != nums2[j]) {
                ans.add(nums2[j++]);
            }
        }
        int result[] = new int[ans.size()];
        for (int k = 0; k < ans.size(); k++) {
            result[k] = ans.get(k);
        }
        return result;
    }
    public static void main(String[] args) {
        int nums1[] = {1, 2, 3, 4, 5};
        int nums2[] = {2, 3, 4, 6, 7};
        int result[] = unionArray(nums1, nums2);
        System.out.println(Arrays.toString(result));
    }
}
