package StackAndQueue.ImplementMinStack;

import java.util.Stack;

public class Bruteforce {}
// BETTER
// T.C. - O(N) & S.C. - O(N)
class MinStack {
    Stack<Integer> st;

    MinStack() {
        st = new Stack<>();
    }

    void push(int val) {
        st.push(val);
    }

    void pop() {
        if (!st.isEmpty()) {
            st.pop();
        }
    }

    int top() {
        if (st.isEmpty()) return -1;

        return st.peek();
    }

    int getMin() {
        if (st.isEmpty()) return -1;

        int min = Integer.MAX_VALUE;

        for (int num: st) {
            min = Math.min(min, num);
        }

        return min;
    }
}