package Recursion;

public class QuickSortAlgo {
    void quickSort(int nums[], int low, int high) {
        if (low < high) {
            int pivotIndex = partition(nums, low, high);

            quickSort(nums, low, pivotIndex-1);
            quickSort(nums, pivotIndex+1, high);
        }
    }

    int partition(int nums[], int low, int high) {
        int i = low;
        int j = high;
        int pivot = low;

        while (i < j) {
            while (i <= high && nums[i] <= nums[pivot]) i++;
            
            while (j >= low && nums[j] > nums[pivot]) j--;

            if (i < j) swap(nums, i, j);
        }
        swap(nums, low, j);
        
        return j;
    }

    void swap (int nums[], int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}