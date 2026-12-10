import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valToIndex = new HashMap<>();
        
        // 1. Store each number's initial index
        for (int i = 0; i < nums.length; i++) {
            valToIndex.put(nums[i], i);
        }
        
        // 2. Process each operation in O(1) time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int idx = valToIndex.get(oldVal);
            nums[idx] = newVal;
            
            // Update the map with the new value's position
            valToIndex.remove(oldVal);
            valToIndex.put(newVal, idx);
        }
        
        return nums;
    }
}