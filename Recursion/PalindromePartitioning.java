package Recursion;

import java.util.ArrayList;
import java.util.List;

public class PalindromePartitioning {
    List<List<String>> func (String str) {
        List<List<String>> list = new ArrayList<>();

        if (str == null || str.length() == 0) return list;

        palindromePartition(0, str, list, new ArrayList<>());

        return list;
    }

    void palindromePartition(int index, String str, List<List<String>> list, List<String> curr) {
        if (index == str.length()) {
            list.add(new ArrayList<>(curr));
            return ;
        }

        for (int i=index; i<str.length(); i++) {
            if (validPalindrome(str, index, i)) {
                // TAKE
                curr.add(str.substring(index, i+1));
                palindromePartition(i+1, str, list, curr);
                // BACKTRACK
                curr.remove(curr.size()-1);
            }
        }
    }

    boolean validPalindrome(String str, int s, int e) {
        while (s <= e) {
            if (str.charAt(s) != str.charAt(e)) return false;
            s++;
            e--;
        }
        return true;
    }
}