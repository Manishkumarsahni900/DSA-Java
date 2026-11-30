import java.util.HashSet;
import java.util.Set;
public class SubArrayBitWiseOR {
    public static int subarrayBitwiseORs(int[] arr) {

        Set<Integer> ans = new HashSet<>();
        Set<Integer> prev = new HashSet<>();
        for(int num : arr) {
            Set<Integer> curr = new HashSet<>();
            curr.add(num);
            for(int val : prev) {
                curr.add(val | num);
            }
            ans.addAll(curr);
            prev = curr;
        }
        return ans.size();
    }
    public static void main(String[] args) {
        int[] arr = {1, 2};
        System.out.println(subarrayBitwiseORs(arr));
    }
}
