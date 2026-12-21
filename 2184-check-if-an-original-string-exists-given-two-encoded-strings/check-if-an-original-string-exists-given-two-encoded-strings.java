class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        // diff ranges from -999 to +999, so shift by +1000 to get [0, 2000]
        Boolean[][][] memo = new Boolean[m + 1][n + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int m = s1.length();
        int n = s2.length();

        // Base case: both strings reached the end
        if (i == m && j == n) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // 1. If s1[i] is a digit, try all possible numeric splits (1, 2, or 3 digits)
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < m && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                // s1 adds `val` wildcards -> diff increases by val
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    res = true;
                    break;
                }
            }
        }
        // 2. If s2[j] is a digit, try all possible numeric splits (1, 2, or 3 digits)
        else if (j < n && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                // s2 adds `val` wildcards -> diff decreases by val
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    res = true;
                    break;
                }
            }
        }
        // 3. Both are letters (or at end of string), and they are currently aligned
        else if (diff == 0) {
            if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }
        // 4. s1 has extra wildcards (diff > 0), consume one letter from s2
        else if (diff > 0) {
            if (j < n) {
                res = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        }
        // 5. s2 has extra wildcards (diff < 0), consume one letter from s1
        else { // diff < 0
            if (i < m) {
                res = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}