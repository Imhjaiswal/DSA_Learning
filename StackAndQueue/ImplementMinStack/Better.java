package StackAndQueue.ImplementMinStack;

import java.util.Stack;

public class Better {}

// BETTER
// T.C. - O(1) & S.C. - O(2N)
class MinStack {
    Stack<Integer> st;
    Stack<Integer> minSt;

    MinStack() {
        st = new Stack<>();
        minSt = new Stack<>();
    }

    void push (int val) {
        st.push(val);

        if (minSt.isEmpty() || val <= minSt.peek()) {
            minSt.push(val);
        }
    }

    int pop () {
        if (st.isEmpty()) return -1;

        int val = st.pop();

        if (val == minSt.peek()) {
            minSt.pop();
        }
        return val;
    }

    int top () {
        return st.peek();
    }

    int getMin() {
        return minSt.peek();
    }
}

// BETTER 2 
// T.C. - O(1) & S.C. - O(N)
class MinStackBetter {
    Stack<int[]> st;

    MinStackBetter () {
        st = new Stack<>();
    }

    void push (int val) {
        int min = val;

        if (!st.isEmpty()) {
            min = Math.min(min, st.peek()[1]);
        }

        st.push(new int[]{val, min});
    }

    int pop() {
        int val = st.peek()[0];

        if (!st.isEmpty()) {
            st.pop();
        }
        return val;
    }

    int top() {
        return st.peek()[0];
    }

    int getMin(){
        return st.peek()[1];
    }
}