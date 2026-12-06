package StackAndQueue;

import java.util.Stack;

public class NextGreaterElement {
    // Bruteforce
    // T.C. - O(N**2) & S.C. - O(N)
    int[] Bruteforce (int nums[]) {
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
        }

        return nge;
    }

    // OPTIMAL
    // T.C. - O(N) & S.C. - O(N)
    int[] optimal (int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int[]nge = new int[n];
        Stack<Integer> st = new Stack<>();
        int i = n-1;

        while (i >= 0) {
            while (!st.isEmpty() && st.peek() <= nums[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                nge[i] = -1;
            } else {
                nge[i] = st.peek();
            }

            st.push(nums[i]);

            i--;
        }
        return nge;
    }
}
