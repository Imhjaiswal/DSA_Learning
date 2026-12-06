package StackAndQueue;

import java.util.Stack;

public class OnlineStockSpan {
    // BRUTEFORCE
    // T.C. - O(N**2) & S.C. - O(N)
    int[] bruteforce (int prices[]) {
        if (prices == null || prices.length == 0) return new int[]{};

        int n = prices.length;
        int[] stockSpan = new int[n];

        for (int i=n-1; i>=1; i--) {
            int count = 1;
            for (int j=i-1; j>=0; j--) {
                if (prices[j] <= prices[i]) {
                    count++;
                } else {
                    break;
                }
            }
            stockSpan[i] = count;
        }

        stockSpan[0] = 1;

        return stockSpan;
    }

    // BETTER
    // T.C. - O(N)

    int[] span (int prices[]) {
        if (prices == null || prices.length == 0) return new int[]{};

        int n = prices.length;
        int pge[] = prevGreater(prices);
        int stockSpan[] = new int[n];
        stockSpan[0] = 1;

        for (int i=1; i<n; i++) {
            stockSpan[i] = i - pge[i];
        }
        return stockSpan;
    }

    int[] prevGreater (int nums[]) {
        if (nums == null || nums.length == 0) return new int[]{};

        int n = nums.length;
        int pge[] = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i=0; i<n; i++) {
            while (!st.isEmpty() && nums[st.peek()] <= nums[i]) {
                st.pop();
            }

            pge[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }
        return pge;
    }
}

class StockSpan {
    Stack<int[]> st;

    StockSpan () {
        st = new Stack<>();
    }

    int next(int price) {
        int span = 1;

        while (!st.isEmpty() && st.peek()[0] <= price) {
            span += st.pop()[1];
        }

        st.push(new int[]{price, span});

        return span;
    }
}