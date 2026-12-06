package Recursion;

import java.util.List;

public class CombinationSumI {
    void combinationSum (int nums[], int index, int target, List<List<Integer>> list, List<Integer> curr) {
        if (nums == null) return ;

        if (index == nums.length){   
            if (target == 0) {
                list.add(curr);
            }
            return ;
        }
        
        if (nums[index] <= target) {
            // TAKE CURRENT ELEMENT MULTIPLE TIMES
            curr.add(nums[index]);
            combinationSum(nums, index, target - nums[index], list, curr);
            // BACKTRACK
            curr.remove(curr.size()-1);
        }
        // NOT PICK, MOVE TO NEXT ELEMENT
        combinationSum(nums, index+1, target, list, curr);
    }
}