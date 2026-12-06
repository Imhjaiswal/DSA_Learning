package StackAndQueue.ExpressionConversion;

import java.util.Stack;

public class PrefixToInfix {
    // T.C. - O(N**2) & S.C. - O(N**2)
    String prefixToInfix (String str) {
        if (str == null || str.length() == 0) return "";

        Stack<String> st = new Stack<>();

        for (int i=str.length()-1; i>=0; i--) {
            char ch = str.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                st.push(String.valueOf(ch));
            }
            else {
                String s1 = st.pop();
                String s2 = st.pop();

                String S = "("+ s1 + ch + s2 +")";
                st.push(S);
            }
        }
        return st.pop();
    }
}