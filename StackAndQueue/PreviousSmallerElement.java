package StackAndQueue;

import java.util.Stack;

public class PreviousSmallerElement {
    // BRUTEFORCE
    // T.C. - O(N**2) & S.C. - O(N)
    int[] bruteforce (int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int[]nse = new int[n];

        for (int i=n-1; i>=0; i--) {
            nse[i] = -1;
            for (int j=i-1; j>=0; j--) {
                if (nums[j] < nums[i]) {
                    nse[i] = nums[j];
                    break;
                }
            }
        }
        return nse;
    }

    // OPTIMAL 
    // T.C. - O(2N) & S.C. - O(2N)
    int[] optimal (int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int[]pse = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i=0; i<n; i++) {
            while (!st.isEmpty() && st.peek() >= nums[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                pse[i] = -1;
            } else {
                pse[i] = st.peek();
            }

            st.push(nums[i]);
        }
        return pse;
    }
}
