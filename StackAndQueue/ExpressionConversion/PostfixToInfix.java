package StackAndQueue.ExpressionConversion;

import java.util.Stack;

public class PostfixToInfix {
    // T.C. - O(N**2) & S.C. - O(N**2)
    String postfixToInfix (String str) {
        if (str == null || str.length() == 0) return "";

        Stack<String> st = new Stack<>();

        for (int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                st.push(String.valueOf(ch));
            }
            else {
                String s1 = st.pop();
                String s2 = st.pop();
                String s = "(" + s2 + ch + s1 + ")";

                st.push(s);
            }
        }
        return st.pop();
    }
}