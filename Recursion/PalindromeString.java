package Recursion;

public class PalindromeString {
    boolean checkPalindrome (String str, int s, int e) {
        if (str == null || str.length() == 0) return false;
        // BASE CONDITION
        if (s >= e) return true;
        // AT ANY POINT IF CHARACTERS ARE NOT SAME
        if (str.charAt(s) != str.charAt(e)) return false;
        // RECURSION
        return checkPalindrome(str, s+1, e-1);
    }
}