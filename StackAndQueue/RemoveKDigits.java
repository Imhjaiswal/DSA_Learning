package StackAndQueue;

import java.util.Stack;

public class RemoveKDigits {
    // OPTIMAL
    // T.C. - O(2N) & S.C. - O(N)
    // USING STACK
    String smallestNum (String str, int k) {
        if (str == null || str.length() == 0 || k >= str.length()) return "0";

        Stack<Character> st = new Stack<>();

        for (char ch: str.toCharArray()) {
            while (!st.isEmpty() && k > 0 && st.peek() > ch) {
                st.pop();
                k--;
            }
            st.push(ch);
        }

        while (k > 0 && !st.isEmpty()) {
            st.pop();
            k--;
        }

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        ans.reverse();

        int i = 0;
        while (i < ans.length() && ans.charAt(i) == '0') {
            i++;
        }

        String result = ans.substring(i);

        return result.isEmpty() ? "0" : result;
    }

    // USING STRING BUILDER
    // THIS REMOVES 1 EXTRA SPACE
    String smallestNum2 (String str, int k) {
        if (str == null || str.length() == 0 || k >= str.length()) return "0";

        StringBuilder sb = new StringBuilder();

        for (char ch: str.toCharArray()) {
            while (sb.length() > 0 && k > 0 && sb.charAt(sb.length()-1) > ch) {
                sb.deleteCharAt(sb.length()-1);
                k--;
            }

            sb.append(ch);
        }

        while (k > 0 && sb.length() > 0) {
            sb.deleteCharAt(sb.length()-1);
            k--;
        }

        int i = 0;
        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }

        String result = sb.substring(i);

        return result.isEmpty() ? "0" : result;
    }
}