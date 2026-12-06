package StackAndQueue;

import java.util.Stack;

public class NextGreaterElement2 {
    // BRUTEFORCE
    // T.C. - O(N**2) & S.C. - O(2N)
    int[] bruteforce (int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int[] nge = new int[n];

        for (int i=0; i<n; i++) {
            nge[i] = -1;

            for (int j=i+1; j<n; j++) {
                if (nums[j] > nums[i]) {
                    nge[i] = nums[j];
                    break;
                }
            }

            for (int j=0; j<i; j++) {
                if (nums[j] > nums[i]) {
                    nge[i] = nums[j];
                    break;
                }
            }
        }

        return nge;
    }

    // BETTER
    // T.C. - < O(N**2) & S.C. - O(2N)
    int[] better (int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int[] nge = new int[n];

        for (int i=0; i<n; i++) {
            nge[i] = -1;
            for (int j=i+1; j<i+n; j++) {
                int index = j % n;
                if (nums[index] > nums[i]) {
                    nge[i] = nums[index];
                    break;
                }
            }
        }
        return nge;
    }

    // OPTIMAL
    // T.C. - O(4N) & S.C. - O(N) + O(2N) -- 2N FOR STACK STORING 2x VALUES
    int[] optimal (int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int[]nge = new int[n];
        Stack<Integer> st = new Stack<>();
        int i = 2*n-1;

        while (i >= 0) {
            while (!st.isEmpty() && st.peek() <= nums[i%n]) {
                st.pop();
            }

            if (i < n) {
                if (st.isEmpty()) {
                    nge[i] = -1;
                } else {
                    nge[i] = st.peek();
                }
            }

            st.push(nums[i]);
            i--;
        }
        return nge;
    }
}