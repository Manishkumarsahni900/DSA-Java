import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class FrequencyCount {
    public static List<List<Integer>> countFrequencies(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        List<List<Integer>> list = new ArrayList<>();

        for (int key : map.keySet()) {
            list.add(Arrays.asList(key, map.get(key)));
        }

        return list;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3, 1, 1, 4};
        
        List<List<Integer>> result = countFrequencies(nums);
        System.out.println(result);
    }
}
