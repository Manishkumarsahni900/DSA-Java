import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FindAllRepeatingEle {
    public static List<Integer> findRepeatingElements(int[] nums) {
        // Your code goes here
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for(int key : map.keySet()){
            int count = map.get(key);
            if(count == 2){
                ans.add(key);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3, 4, 4, 5};
        List<Integer> result = findRepeatingElements(nums);
        System.out.println(result);
    }
}
