package Recursion;

import java.util.ArrayList;
import java.util.List;

public class SubSeqWithSumK {
    void subSeqWithSumK(int nums[], int index, List<Integer> curr, List<List<Integer>> list, int K, int sum) {
        if (nums == null) return ;

        if (index == nums.length) {
            if (sum == K) {
                list.add(new ArrayList<>(curr));
            }
            return ;
        }

        // PICK
        curr.add(nums[index]);
        sum += nums[index];
        subSeqWithSumK(nums, index+1, curr, list, K, sum);

        // BACKTRACK
        sum -= nums[index];
        curr.remove(curr.size()-1);
        subSeqWithSumK(nums, index+1, curr, list, K, sum);
    }

    // FIND FIRST/ONE SUB-SEQ ONLY
    boolean oneSubSeqWithSumK(int nums[], int index, List<Integer> curr, List<List<Integer>> list, int K, int sum) {
        if (nums == null) return false;

        if (index == nums.length) {
            if (sum == K) {
                list.add(new ArrayList<>(curr));
                return true;
            }
            return false;
        }

        // PICK
        curr.add(nums[index]);
        sum += nums[index];
        if (oneSubSeqWithSumK(nums, index+1, curr, list, K, sum)) {
            return true;
        }

        // BACKTRACK
        sum -= nums[index];
        curr.remove(curr.size()-1);
        if (oneSubSeqWithSumK(nums, index+1, curr, list, K, sum)) {
            return true;
        }
        return false;
    }

    // FIND COUNT OF SUB-SEQ WITH SUM K
    int countSubSeqWithSumK(int nums[], int index, int K, int sum) {
        if (nums == null) return 0;

        if (index == nums.length) {
            if (sum == K) return 1;
            return 0;
        }

        // PICK
        sum += nums[index];
        int l = countSubSeqWithSumK(nums, index+1, K, sum);

        // BACKTRACK
        sum -= nums[index];
        int r = countSubSeqWithSumK(nums, index+1, K, sum);
        
        return l + r;
    }
}
