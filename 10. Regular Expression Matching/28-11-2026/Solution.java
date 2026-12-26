
public class Solution {
    public boolean isMatch(String s, String p) {
        return isMatch(s, p, 0, 0);
    }

    private boolean isMatch(String s, String p, int i, int j) {
        if (j >= p.length()) {
            return i >= s.length();
        }

        boolean currentMatch = i < s.length() && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            return isMatch(s, p, i, j + 2) || (currentMatch && isMatch(s, p, i + 1, j));
        }

        return currentMatch && isMatch(s, p, i + 1, j + 1);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.isMatch("aab", "c*a*b")); // true
        System.out.println(solution.isMatch("mississippi", "mis*is*p*.")); // false
        System.out.println(solution.isMatch("ab", ".*")); // true
        System.out.println(solution.isMatch("aa", "a")); // false
        System.out.println(solution.isMatch("ab", "a*")); // true
        System.out.println(solution.isMatch("aaa", "a*a")); // true
        System.out.println(solution.isMatch("ab", ".*c")); // false
        System.out.println(solution.isMatch("aaaaaaaaaaaaaaaaaaab", "a*a*a*a*a*a*a*a*a*a*")); // true
    }
}
