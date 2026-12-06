package Recursion;

public class MergeSortAlgo {
    // T.C. - O(N*logN) & S.C. - O(N)
    void mergeSort (int nums[], int low, int high) {
        if (low >= high) return ;

        int mid = low + (high-low)/2;
        // DIVIDE LEFT
        mergeSort(nums, low, mid);
        // DIVIDE RIGHT
        mergeSort(nums, mid+1, high);
        // MERGE WHILE BACKTRACKING
        merge(nums, low, mid, high);
    }

    void merge(int nums[], int low, int mid, int high) {
        if (nums == null || nums.length == 0) return ;

        int left = low;
        int right = mid+1;
        int index = 0;
        int[]ans = new int[high-low+1];

        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
                ans[index++] = nums[left++];
            } else {
                ans[index++] = nums[right++];
            }
        }

        while (left <= mid) {
            ans[index++] = nums[left++];
        }

        while (right <= high) {
            ans[index++] = nums[right++];
        }

        for (int i=0; i<ans.length; i++) {
            nums[low+i] = ans[i];
        }
    }
}