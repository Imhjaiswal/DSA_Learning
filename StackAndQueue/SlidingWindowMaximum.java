package StackAndQueue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class SlidingWindowMaximum {
    // BRUTEFORCE
    // T.C. - O(N-K+1) * O(K) ; WORST - O(N*K)
    //  & S.C. - O(N-K+1)
    int[] bruteForce (int nums[], int k) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int ans[] = new int[n-k+1];

        for (int i=0; i<n-k; i++) {
            int maxi = nums[i];
            for (int j=i+1; j<i+k; j++) {
                maxi = Math.max(maxi, nums[j]);
            }
            ans[i] = maxi;
        }
        return ans;
    }

    // OPTIMAL
    // T.C. - O(N) & S.C. - O(K)
    int[] sWMax (int nums[], int k) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int ans[] = new int[n];
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i=0; i<n; i++) {
            // REMOVE INDEX OUTSIDE CURRENT WINDOW
            while (!dq.isEmpty() && dq.peekFirst() <= i-k) {
                dq.pollFirst();
            }

            // REMOVE SMALLER OR EQUAL ELEMENT
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }

            // ADD CURRENT INDEX
            dq.offerLast(i);

            // STORE MAXIMUM WHEN WINDOW IS COMPLETE
            if (i >= k-1) {
                ans[i-k+1] = nums[dq.peekFirst()];
            }
        }
        return ans;
    }
}