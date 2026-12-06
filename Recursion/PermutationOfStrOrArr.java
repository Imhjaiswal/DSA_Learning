package Recursion;

import java.util.ArrayList;
import java.util.List;

public class PermutationOfStrOrArr {
    // BRUTEFORCE
    // T.C. - O(N! * N) & S.C. - O(N! * N) + O(2N)
    void permutation (int nums[], boolean[] freq, List<List<Integer>> list, List<Integer> curr) {
        if (curr.size() == nums.length) {
            list.add(new ArrayList<>(curr));
            return ;
        }

        for (int i=0; i<nums.length; i++) {
            if (!freq[i]) {
                // TAKE
                curr.add(nums[i]);
                freq[i] = true;

                permutation(nums, freq, list, curr);

                // BACKTRACK
                curr.remove(curr.size()-1);
                freq[i] = false;
            }
        }
    }

    List<List<Integer>> func (int nums[]) {
        List<List<Integer>> list = new ArrayList<>();

        if (nums == null || nums.length == 0) return list;

        permutation(nums, null, list, null);

        return list;
    }

    // OPTIMAL
    // T.C. - O(N! * N) & S.C. - O(N! * N)
    void permute (int index, int nums[], List<List<Integer>> list) {
        if (index == nums.length) {
            List<Integer> curr = new ArrayList<>();

            for (int n: nums) {
                curr.add(n);
            }

            list.add(curr);
            return ;
        }

        for (int i=index; i<nums.length; i++) {
            // TAKE
            swap(nums, index, i);
            permute(index+1, nums, list);
            // NOT TAKE
            swap(nums, index, i);
        }
    }

    void swap (int nums[], int first, int second) {
        if (nums == null || nums.length == 0) return ;

        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }

    List<List<Integer>> funcOptimal (int nums[]) {
        List<List<Integer>> list = new ArrayList<>();
        if (nums == null || nums.length == 0) return list;

        permute(0, nums, list);

        return list;
    }
}