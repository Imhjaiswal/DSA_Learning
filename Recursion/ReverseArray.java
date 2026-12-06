package Recursion;

public class ReverseArray {
    int[] reverseArr (int nums[], int start, int end) {
        if (nums == null || nums.length == 0) return nums;

        // BASE CONDITION
        if (start >= end) return nums;

        // SWAP
        int temp = nums[start];
        nums[start] = nums[end];
        nums[end] = temp;

        // RECURSION
        return reverseArr(nums, start+1, end-1);
    }
}