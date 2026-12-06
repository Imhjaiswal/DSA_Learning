package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class CombinationSum2 {
    // BRUTEFORCE
    // T.C. - & S.C. -
    List<List<Integer>> bruteforce (int nums[], int target) {
        HashSet<List<Integer>> set = new HashSet<>();

        Arrays.sort(nums);

        combSum(nums, 0, target, new ArrayList<>(), set);

        return new ArrayList<>(set);
    }

    void combSum (int nums[], int index, int target, List<Integer> curr, HashSet<List<Integer>> list) {
        if (nums == null) return ;

        if (index == nums.length) {
            if (target == 0) {
                list.add(new ArrayList<>(curr));
            }
            return ;
        }

        if (nums[index] <= target) {
            curr.add(nums[index]);
            combSum(nums, index+1, target-nums[index], curr, list);

            curr.remove(curr.size()-1);
        }
        combSum(nums, index+1, target, curr, list);
    }

    // OPTIMAL
    void combinationSum (int index, int target, int nums[], List<Integer> curr, HashSet<List<Integer>> list) {
        if (nums == null) return;

        if (target == 0) {
            list.add(new ArrayList<>(curr));
            return ;
        }

        for (int i=index; i<nums.length; i++) {
            if (i > index && nums[i] == nums[i-1]) continue;

            if (nums[i] > target) break;

            // TAKE
            curr.add(nums[i]);
            combinationSum(i+1, target-nums[i], nums, curr, list);
            // BACKTRACK
            curr.remove(curr.size()-1);
        }
    }
}
