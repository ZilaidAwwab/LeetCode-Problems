package Blind_75;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

public class TopKFrequent {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        // Mapping elements into the HashMap
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Creating a List, that contain Lists, which will store the element(s) according to their frequencies on the List's Index
        // If 1 and 3 occured 4 times, then on index 4 there will be {1, 3}
        List<List<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i < nums.length + 1; i++) {
            bucket.add(new ArrayList<>());
        }
        
        for (int key : map.keySet()) {
            int freq = map.get(key);
            bucket.get(freq).add(key);
        }

        int[] result = new int[k];
        int pos = 0;

        for (int i = bucket.size() - 1; i >= 0; i--){
            if (!bucket.get(i).isEmpty()) {
                for (int j = 0; j < bucket.get(i).size() && pos < k; j++) {
                    result[pos] = bucket.get(i).get(j);
                    pos++;
                }
            }
        }

        return result; 
    }
}
