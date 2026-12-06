package Recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class SubSet2 {
    // BRUTEFORCE
    // T.C. - O(2^N * N) & S.C. - O(2^N * N)
    // THIS CONTAINS DUPLICATE ELEMENTS & WE HAVE TO ONLY FIND NON-REPEATING SUBSETS
    // SO, FOR THIS WE NEED TO SORT ARRAY BEFORE STARTING TO SOLVING THE PROBLEM
    // ARRAYS.SORT(NUMS);
    void subset(int index, int nums[], List<Integer> curr, HashSet<List<Integer>> list) {
        if (index == nums.length) {
            list.add(new ArrayList<>(curr));
            return ;
        }

        // TAKE
        curr.add(nums[index]);
        subset(index+1, nums, curr, list);
        // BACKTRACK
        curr.remove(curr.size()-1);

        // NOT TAKE
        subset(index+1, nums, curr, list);
    }

    // OPTIMAL
    // T.C. - O(2^N) & S.C. - O(2^N)
    // THIS CONTAINS DUPLICATE ELEMENTS & WE HAVE TO ONLY FIND NON-REPEATING SUBSETS
    // SO, FOR THIS WE NEED TO SORT ARRAY BEFORE STARTING TO SOLVING THE PROBLEM
    // ARRAYS.SORT(NUMS);
    void subsets(int index, int nums[], List<Integer> curr, List<List<Integer>> list) {
        if (index == nums.length) {
            list.add(new ArrayList<>(curr));
            return ;
        }

        // TAKE
        curr.add(nums[index]);
        subsets(index+1, nums, curr, list);
        // BACKTRACK
        curr.remove(curr.size()-1);

        // SKIP DUPLICATES
        while (index+1 < nums.length && nums[index] == nums[index+1]) {
            index++;
        }

        // NOT TAKE
        subsets(index+1, nums, curr, list);
    }

    // OPTIMAL 2 
    void subsets2 (int index, int nums[], List<Integer>curr, List<List<Integer>> list) {
        if (index == nums.length) {
            list.add(new ArrayList<>(curr));
            return ;
        }

        for (int i=index; i<nums.length; i++) {
            if (i > index && nums[i] == nums[i-1]) continue;

            // TAKE
            curr.add(nums[i]);
            subsets2(i+1, nums, curr, list);
            // BACKTRACK
            curr.remove(curr.size()-1);
        }
    }
}