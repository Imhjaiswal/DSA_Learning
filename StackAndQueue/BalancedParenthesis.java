package StackAndQueue;

import java.util.Stack;

public class BalancedParenthesis {
    boolean checkString (String s) {
        if (s == null || s.length() == 0) return false;

        Stack<Character> st = new Stack<>();

        for (int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                st.push(ch);
            } else {
                if (st.isEmpty()) return false;

                char top = st.pop();

                if (ch == ')' && top != '(' || 
                    ch == ']' && top != '[' ||
                    ch == '}' && top != '{') {
                    return false;
                }
            }
        }

        return st.isEmpty();
    }

    boolean checkStringUsingArray (char[] s) {
        if (s == null || s.length == 0) return false;

        Stack<Character> st = new Stack<>();

        for (int i=0; i<s.length; i++) {
            char ch = s[i];

            if (ch == '(' || ch == '[' || ch == '{') {
                st.push(ch);
            } else {
                if (st.isEmpty()) return false;

                char top = st.pop();

                if (ch == ')' && top != '(' || 
                    ch == ']' && top != '[' ||
                    ch == '}' && top != '{') {
                    return false;
                }
            }
        }

        return st.isEmpty();
    }
}