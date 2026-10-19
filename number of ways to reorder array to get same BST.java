
import java.util.*;

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Step 2: Create an empty list
        List<Integer> result = new ArrayList<>();

        // Step 3: Find the target indices
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                result.add(i);
            }
        }

        // Step 4: Return the result
        return result;
    }
}
