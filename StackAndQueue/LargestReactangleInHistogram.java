package StackAndQueue;

import java.util.Stack;

public class LargestReactangleInHistogram {
    // BRUTEFORCE
    // T.C. - O(N**2) & S.C. - O(1)
    int bruteForce(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int n = nums.length;
        int maxArea = 0;

        for (int i=0; i<n; i++) {
            int minHeight = nums[i];
            for (int j=i; j<n; j++) {
                minHeight = Math.min(minHeight, nums[j]);
                int area = minHeight * (j - i - 1);
                maxArea = Math.max(maxArea, area);
            }
        }
        return maxArea;
    }

    // BETTER
    // T.C. - O(3N) & S.C. - O(4N)
    int largestRectangle(int nums[]) {
        if (nums == null || nums.length == 0)
            return 0;

        int nse[] = nextSmaller(nums);
        int pse[] = previousSmaller(nums);
        int n = nums.length;
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            int area = nums[i] * (nse[i] - pse[i] - 1);
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }

    int[] previousSmaller(int nums[]) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        int n = nums.length;
        int pse[] = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            pse[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }
        return pse;
    }

    int[] nextSmaller(int nums[]) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        int n = nums.length;
        int nse[] = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            nse[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }
        return nse;
    }

    // OPTIMAL
    // T.C. - O(N) & S.C. - O(N)
     public int largestRectangleArea(int[] heights) {

        if (heights == null || heights.length == 0) return 0;

        int n = heights.length;
        int maxArea = 0;

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {
            int currHeight = (i == n) ? 0 : heights[i];

            while (!st.isEmpty() && heights[st.peek()] > currHeight) {
                int height = heights[st.pop()];
                int pse = st.isEmpty() ? -1 : st.peek();
                int width = i - pse - 1;
                int area = height * width;
                maxArea = Math.max(maxArea, area);
            }

            if (i < n) st.push(i);
        }
        return maxArea;
    }
}