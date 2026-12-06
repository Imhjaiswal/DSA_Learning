package Recursion;

public class FirstOccurance {
    int firstOccurance (int nums[], int i, int el) {
        if (i == nums.length) return -1;
        
        if (nums[i] == el) return i;

        return firstOccurance(nums, i+1, el);
    }
}