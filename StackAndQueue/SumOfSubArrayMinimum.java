package StackAndQueue;

import java.util.Stack;

public class SumOfSubArrayMinimum {
    // BRUTEFORCE
    // T.C. - O(N**2) & S.C. - O(1)
    int bruteforce (int nums[]) {
        if (nums == null || nums.length == 0) return 0;

        int sum = 0;
        int n = nums.length;
        int mod = (int) 10^9+7;
        
        for (int i=0; i<n; i++) {
            int min = nums[i];
            for (int j=i; j<n; j++) {
                min = Math.min(min, nums[j]);
                sum = (sum + min) % mod;
            }
        }
        return sum;
    }

    // OPTIMAL
    // T.C. - O(3N) & S.C. - O(4N)
    int optimal (int nums[]) {
        if (nums == null || nums.length == 0) return 0;

        int[] pse = prevSmaller(nums);
        int[] nse = nextSmaller(nums);
        int n = nums.length;
        long sum = 0;
        int mod = 1_000_000_007;

        for (int i=0; i<n; i++) {
            long contribution = (long) nums[i] * (i - pse[i]) * (nse[i] - i);

            sum = (sum + contribution) % mod;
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
}