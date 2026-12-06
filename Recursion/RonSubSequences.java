package Recursion;

import java.util.ArrayList;
import java.util.List;

public class RonSubSequences {
    void subSeq (int nums[], int index, List<Integer> current, List<List<Integer>> list) {
        if (nums == null || nums.length == 0) return;

        if (index >= nums.length) {
            list.add(new ArrayList<>(current));
            return;
        }

        // PICK
        current.add(nums[index]);
        subSeq(nums, index+1, current, list);

        // BACKTRACK
        current.remove(current.size()-1);

        // NOT PICK
        subSeq(nums, index+1, current, list);
    }

    // FIND COUNT OF SUB-SEQ
    int countSubSeq(int nums[], int index) {
        if (nums == null) return 0;

        if (index == nums.length) return 1;

        // AS BOTH BRANCHES MAKE SAME NUMBER OF SUB-SEQ WE CAN DIRECTLY MULTIPLY BY 2
        return 2 * countSubSeq(nums, index+1);
    }
}