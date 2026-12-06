package StackAndQueue.ExpressionConversion;

import java.util.Stack;

public class InfixToPostfix {
    // T.C. - O(N) + O(N)
    // S.C. - O(N) + O(N) -- 1 for stack & 1 for string
    String func (String str) {
        if (str == null || str.length() == 0) return "";

        Stack <Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();
        // String ans = "";

        for (int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            
            // OPERAND
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                ans.append(ch);
            }
            // OPENING BRACKET
            else if (ch == '(') {
                st.push(ch);
            }
            // CLOSING BRACKET
            else if (ch == ')') {
                while (!st.isEmpty() && st.peek() != '(') {
                    ans.append(st.pop());
                }
                if (!st.isEmpty()) st.pop();
            }
            // OPERATOR
            else {
                while (!st.isEmpty() && st.peek() != '(' 
                && (priority(ch) < priority(st.peek()) 
                || (priority(ch) == priority(st.peek()) && ch != '^')) ) {
                    ans.append(st.pop());
                }
                st.push(ch);
            }
        }

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.toString();
    }

    int priority (char ch) {
        if (ch == '^') {
            return 3;
        }
        else if (ch == '*' || ch == '/') {
            return 2;
        }
        else if (ch == '+' || ch == '-') {
            return 1;
        }
        else {
            return -1;
        }
    }
}
