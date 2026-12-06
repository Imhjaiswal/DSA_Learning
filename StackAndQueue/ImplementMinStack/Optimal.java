package StackAndQueue.ImplementMinStack;

import java.util.Stack;

public class Optimal {}

// OPTIMAL
// T.C. - O(1) & S.C. - O(1)
class MinStack {
    Stack<Integer> st;
    int min = Integer.MAX_VALUE;

    MinStack() {
        st = new Stack<>();
    }

    void push (int val) {
        if (st.isEmpty()) {
            min = val;
            st.push(val);
        }
        else {
            if (val > min) {
                st.push(val);
            }
            else {
                st.push((2*val)-min);
                min = val;
            }
        }
    }

    void pop () {
        if (st.isEmpty()) return ;

        if (st.peek() < min) {
            min = (2*min) - st.peek();
        }
        st.pop();
    }

    int top () {
        if (st.isEmpty()) return -1;

        if (min < st.peek()) return st.peek();
        else return min;
    }

    int getMin() {
        return min;
    }
}