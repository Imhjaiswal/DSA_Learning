package StackAndQueue;

import java.util.Stack;

public class SumOfSubArrayRanges {
    // BRUTEFORCE
    // T.C. - & S.C. -
    int bruteforce (int nums[]) {
        if (nums == null || nums.length == 0) return 0;

        int sum = 0;
        int n = nums.length;

        for (int i=0; i<n; i++) {
            int mini = nums[i];
            int maxi = nums[i];
            for (int j=i; j<n; j++) {
                mini = Math.min(mini, nums[j]);
                maxi = Math.max(maxi, nums[j]);

                int diff = maxi - mini;
                sum += diff;
            }
        }
        return sum;
    }

    // OPTIMAL
    // T.C. - O(5N) & S.C. - O(8N)
    int sumOfSubArrayRanges (int nums[]) {
        if (nums == null || nums.length == 0) return 0;

        int n = nums.length;
        long sum = 0;
        int pse[] = prevSmaller(nums);
        int nse[] = nextSmaller(nums);
        int nge[] = nextGreater(nums);
        int pge[] = prevGreater(nums);

        for (int i=0; i<n; i++) {
            long maxContri = nums[i] * (i - pge[i]) * (nge[i] - i);
            long minContri = nums[i] * (i - pse[i]) * (nse[i] - i);
            
            sum += maxContri - minContri;
        }
        return (int) sum;
    }

    int[] prevSmaller(int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int[]pse = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i=0; i<n; i++) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            pse[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        return pse;
    }

    int[] nextSmaller(int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int nse[] = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i=n-1; i>=0; i--) {
            while (!st.isEmpty() && nums[st.peek()] > nums[i]) {
                st.pop();
            }

            nse[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }
        return nse;
    }

    int[] prevGreater(int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int[]pse = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i=0; i<n; i++) {
            while (!st.isEmpty() && nums[st.peek()] <= nums[i]) {
                st.pop();
            }

            pse[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        return pse;
    }

    int[] nextGreater(int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int nse[] = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i=n-1; i>=0; i--) {
            while (!st.isEmpty() && nums[st.peek()] < nums[i]) {
                st.pop();
            }

            nse[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }
        return nse;
    }
}