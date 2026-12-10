import java.util.*;

public class RemoveAllDublicates {
    public static List<Integer> removeDuplicates(List<Integer> arr) {
        Set<Integer> set = new HashSet<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.size(); i++) {
            int ele = arr.get(i);
            set.add(ele);
        }
        for (int key : set) {
            ans.add(key);
        }
        return ans;
    }
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(
            Arrays.asList(1, 2, 2, 3, 4, 4, 5)
        );

        List<Integer> result = removeDuplicates(arr);

        System.out.println(result);
    }
}
