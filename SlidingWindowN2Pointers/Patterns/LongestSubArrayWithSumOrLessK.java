package SlidingWindowN2Pointers.Patterns;

public class LongestSubArrayWithSumOrLessK {
    // BRUTEFORCE
    // T.C. - O(N^2) & S.C. - O(1)
    int bruteforce (int nums[], int k) {
        if (nums == null || nums.length == 0 || k < 0) return 0;

        int maxLen = 0;
        int n = nums.length;

        for (int i=0; i<n; i++) {
            int sum = 0;
            for (int j=i; j<n; j++) {
                sum += nums[j];

                if (sum <= k) maxLen = Math.max(maxLen, j-i+1);
                else break;
            }
        }
        return maxLen;
    }

    int[] bruteforceSubArray (int nums[], int k) {
        if (nums == null || nums.length == 0 || k < 0) return new int[]{};

        int maxLen = 0;
        int n = nums.length;
        int start = -1;
        int end = -1;

        for (int i=0; i<n; i++) {
            int sum = 0;
            for (int j=i; j<n; j++) {
                sum += nums[j];

                if (sum <= k) {
                    if (j-i+1 > maxLen) {
                        maxLen = j-i+1;
                        start = i;
                        end = j;
                    }
                }
                else break;
            }
        }

        int ans[] = new int[maxLen];
        for (int i=0; i<maxLen; i++) {
            ans[i] = nums[start+i];
        }

        return ans;
    }

    // BETTER
    // T.C. - O(N) & S.C. - O(1)
    int better (int nums[], int k) {
        if (nums == null || nums.length == 0 || k < 0) return 0;

        int n = nums.length;
        int l = 0;
        int r = 0;
        int maxLen = 0;
        int sum = 0;

        while (r < n) {
            sum += nums[r];

            if (sum <= k) {
                maxLen = Math.max(maxLen, r-l+1);
                r++;
            } 
            else {
                sum -= nums[l];
                l++;
            }
        }
        return maxLen;
    }

    int[] betterSubArray (int nums[], int k) {
        if (nums == null || nums.length == 0 || k < 0) return new int[]{};

        int n = nums.length;
        int l = 0;
        int r = 0;
        int maxLen = 0;
        int sum = 0;
        int start = -1;
        int end = -1;

        while (r < n) {
            sum += nums[r];

            if (sum <= k) {
                if (r-l+1 > maxLen) {
                    maxLen = r-l+1;
                    start = l;
                    end = r;
                }
                r++;
            } 
            else {
                sum -= nums[l];
                l++;
            }
        }
        
        int ans[] = new int[maxLen];
        for (int i=0; i<maxLen; i++) {
            ans[i] = nums[start+i];
        }

        return ans;
    }

    int optimal (int nums[], int k) {
        if (nums == null || nums.length == 0 || k < 0) return 0;

        int n = nums.length;
        int l = 0;
        int r = 0;
        int maxLen = 0;
        int sum = 0;

        while (r < n) {
            sum += nums[r];

            while (sum > k) {
                sum -= nums[l];
                l++;
            }

            maxLen = Math.max(maxLen, r-l+1);
            r++;
        }
        return maxLen;
    }
}