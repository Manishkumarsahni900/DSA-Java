package Strings;

import java.util.HashMap;

public class KthDistinctString {
    public static String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for(int i = 0; i < arr.length; i++){
            if(map.get(arr[i]) == 1){
                count++;
                if(count == k){
                    return arr[i];
                }
            }
        }
        return "";
    }

    public static void main(String[] args) {
        String arr[] = {"d", "b", "c", "b", "c", "a"};
        int k = 2;
        System.out.println(kthDistinct(arr, k));
    }
}
