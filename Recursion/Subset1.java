package Recursion;

import java.util.ArrayList;
import java.util.List;

public class SubSet1 {
    // BRUTEFORCE
    // USING POWERSET 
    // T.C. - O(2^N * N) & S.C. - O(2^N * N)

    // OPTIMAL
    // T.C. - O(2^N) & S.C. - O(2^N)
    // THIS CONTAINS UNIQUE ELEMENTS (NON-DUPLICATES)
    void subsets(int index, int nums[], List<Integer> curr, List<List<Integer>> list) {
        if (nums == null) return ;

        if (index == nums.length) {
            list.add(new ArrayList<>(curr));
        }

        // TAKE
        curr.add(nums[index]);
        subsets(index+1, nums, curr, list);
        // BACKTACK
        curr.remove(curr.size()-1);
        // NOT TAKE
        subsets(index+1, nums, curr, list);
    }

    // HERE WE HAVE TO RETURN SUBSET SUMS IN SORTED ORDER
    // T.C. - O(2^N) & S.C. - O(2^N)
    void subsetSum(int index, int sum, int nums[], List<Integer> sumSubset) {
        if (index == nums.length) {
            sumSubset.add(sum);
        }
        // TAKE
        subsetSum(index+1, sum+nums[index], nums, sumSubset);
        // NOT TAKE
        subsetSum(index+1, sum, nums, sumSubset);
    }
}
