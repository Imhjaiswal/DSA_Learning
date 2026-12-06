package StackAndQueue.ExpressionConversion;

import java.util.Stack;

public class InfixToPrefix {
    // STEPS :-
    // 1. REVERSE OG STRING
    // 2. SWAP '(' TO ')' & VICE-VERSA
    // 3. INFIX TO POSTFIX OF REVERSED STRING
    // 4. REVERS THE POSTFIX STRING

    // T.C. - & S.C. -
    String infixToPostfix (String str) {
        if (str == null || str.length() == 0) return "";

        // STEP 1: REVERSE OG STRING
        str = reverse(str);

        // STEP 2: REPLACE '(' TO ')' & VICE-VERSA
        char[] arr = str.toCharArray();

        for (int i=0; i<arr.length; i++) {
            if (arr[i] == '(') {
                arr[i] = ')';
            }
            else if (arr[i] == ')') {
                arr[i] = '(';
            }
        }

        str = new String(arr);

        // STEP 3: INFIX TO POSTFIX OF REVERSED STRING
        StringBuilder ans = new StringBuilder();
        Stack<Character> st = new Stack<>();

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
                if (!st.isEmpty()) st.pop();;
            }
            // OPERATOR
            else {
                while (!st.isEmpty() && st.peek() != '(' && (priority(ch) < priority(st.peek()) 
                    || (priority(ch) == priority(st.peek()) && ch != '^')) ) {
                    ans.append(st.pop());
                }
                st.push(ch);
            }
        }

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        // STEP 4: REVERSE THE POSTFIX
        return reverse(ans.toString());
    }

    String reverse (String str) { 
        return new StringBuilder(str).reverse().toString();
    }

    int priority (char ch) {
        if (ch == '^') return 3;
        if (ch == '/' || ch == '*') return 2;
        if (ch == '+' || ch == '-') return 1;
        else return -1;
    }
}
