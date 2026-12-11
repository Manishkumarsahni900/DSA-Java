import java.util.HashSet;
import java.util.Set;

public class isSubsetArray {
    public static boolean isSubset(int[] arr1, int[] arr2) {
        Set<Integer> set = new HashSet<>();

        for (int num : arr2) {
            set.add(num);
        }
        for (int num : arr1) {
            if (!set.contains(num)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {

        int[] arr1 = {1,3,4,5,2};
        int[] arr2 = {4,5,2,1,3,7,15};
        boolean result = isSubset(arr1, arr2);
        System.out.println(result);
    }
}
