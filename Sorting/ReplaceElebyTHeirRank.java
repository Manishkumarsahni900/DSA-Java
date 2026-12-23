package Sorting;
import java.util.*;

public class ReplaceElebyTHeirRank {
    public static List<Integer> replaceWithRank(List<Integer> arr) {

        List<Integer> sorted = new ArrayList<>();
        for(int i = 0; i < arr.size(); i++){
            int ele = arr.get(i);
            sorted.add(ele);
        }
        Collections.sort(sorted);

        HashMap<Integer, Integer> map = new HashMap<>();
        int rank = 1;

        for(int i = 0; i < sorted.size(); i++){
            int ele = sorted.get(i);
            if(!map.containsKey(ele)){
                map.put(ele, rank);
                rank++;
            }
        }
        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < arr.size(); i++){
            ans.add(map.get(arr.get(i)));
        }
        return ans;
    }
    public static void main(String[] args) {

        List<Integer> arr = new ArrayList<>(
            Arrays.asList(40,10,20,30)
        );
        List<Integer> ans = replaceWithRank(arr);
        System.out.println(ans);
    }
}
