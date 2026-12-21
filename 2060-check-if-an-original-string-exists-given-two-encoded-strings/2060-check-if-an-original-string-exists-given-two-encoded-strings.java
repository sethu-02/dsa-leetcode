import java.util.*;

class Solution {

    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        return solve(s1, s2, 0, 0, 0);
    }

    public boolean solve(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        // Read numbers from s1
        int x = i;
        int num = 0;

        while (x < s1.length() && Character.isDigit(s1.charAt(x))) {
            num = num * 10 + (s1.charAt(x) - '0');
            x++;

            if (solve(s1, s2, x, j, diff + num)) {
                return true;
            }
        }

        // Read numbers from s2
        int y = j;
        num = 0;

        while (y < s2.length() && Character.isDigit(s2.charAt(y))) {
            num = num * 10 + (s2.charAt(y) - '0');
            y++;

            if (solve(s1, s2, i, y, diff - num)) {
                return true;
            }
        }

        // s1 has extra unknown characters
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (solve(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        // s2 has extra unknown characters
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (solve(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Both characters must match
        if (diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            if (solve(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        visited.add(key);
        return false;
    }
}