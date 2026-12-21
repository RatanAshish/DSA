class Solution {
    private String s1, s2;
    private int n1, n2;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        // Offset diff by +1000 to map [-999, 999] -> [1, 1999]
        this.memo = new Boolean[n1 + 1][n2 + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // 1. Both aligned and pointing to the same letter
        if (diff == 0 && i < n1 && j < n2
                && !Character.isDigit(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {
            if (dfs(i + 1, j + 1, 0)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        // 2. s1 has extra wildcards: absorb a letter from s2
        if (diff > 0 && j < n2 && !Character.isDigit(s2.charAt(j))) {
            if (dfs(i, j + 1, diff - 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        // 3. s2 has extra wildcards: absorb a letter from s1
        if (diff < 0 && i < n1 && !Character.isDigit(s1.charAt(i))) {
            if (dfs(i + 1, j, diff + 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        // 4. Expand digits in s1 (only when diff <= 0 to keep diff bounded)
        if (diff <= 0 && i < n1 && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        // 5. Expand digits in s2 (only when diff >= 0 to keep diff bounded)
        if (diff >= 0 && j < n2 && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }
        return memo[i][j][diff + 1000] = false;
    }
}