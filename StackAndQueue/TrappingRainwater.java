package StackAndQueue;

public class TrappingRainwater {
    // BRUTEFORCE
    // T.C. - O(N**2) & S.C. - O(1)
    int bruteforce(int nums[]) {
        if (nums == null || nums.length == 0) return 0;

        int n = nums.length;
        int totalRainwater = 0;

        for (int i = 0; i < n; i++) {
            int leftMax = 0;
            int rightMax = 0;

            // Find maximum height on the left
            for (int j = 0; j <= i; j++) {
                leftMax = Math.max(leftMax, nums[j]);
            }

            // Find maximum height on the right
            for (int j = i; j < n; j++) {
                rightMax = Math.max(rightMax, nums[j]);
            }

            totalRainwater += Math.min(leftMax, rightMax) - nums[i];
        }
        return totalRainwater;
    }

    // BETTER
    // T.C. - O(3N) & S.C. - O(2N)
    int better(int nums[]) {
        if (nums == null || nums.length == 0) return 0;

        int totalRainwater = 0;
        int n = nums.length;
        int leftMax[] = new int[n];
        int rightMax[] = new int[n];

        leftMax = prefixMax(nums);
        rightMax = suffixMax(nums);

        for (int i = 0; i < n; i++) {
            if (nums[i] < leftMax[i] && nums[i] < rightMax[i]) {
                totalRainwater += Math.min(leftMax[i], rightMax[i]) - nums[i];
            }
        }
        return totalRainwater;
    }

    int[] prefixMax(int[] nums) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        int res[] = new int[nums.length];
        res[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            res[i] = Math.max(res[i - 1], nums[i]);
        }

        return res;
    }

    int[] suffixMax(int[] nums) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        int n = nums.length;
        int res[] = new int[n];
        res[n - 1] = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            res[i] = Math.max(res[i + 1], nums[i]);
        }

        return res;
    }

    // OPTIMAL
    // T.C. - O(N) & S.C. - O(1)
    int optimal (int height[]) {
        if (height == null || height.length == 0) return 0;

        int n = height.length;
        int l = 0;
        int r = n-1;
        int lMax = 0;
        int rMax = 0;
        int trappedWater = 0;

        while (l <= r) {
            lMax = Math.max(lMax, height[l]);
            rMax = Math.max(rMax, height[r]);

            if (lMax < rMax) {
                trappedWater += lMax - height[l];
                l++;
            }
            else {
                trappedWater += rMax - height[r];
                r--;
            }
        }
        return trappedWater;
    }
}