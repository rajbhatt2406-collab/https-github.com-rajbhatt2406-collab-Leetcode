class Solution {
    int[][] dp;

    public int solve(int i, int j, String s1, String s2) {
        if (i < 0 || j < 0) {
            return 0;
        }

        if (s1.charAt(i) == s2.charAt(j)) {
            return dp[i][j] = 1 + solve(i - 1, j - 1, s1, s2);
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int a = solve(i - 1, j, s1, s2);
        int b = solve(i, j - 1, s1, s2);

        return dp[i][j] = Math.max(a, b);
    }

    public int longestCommonSubsequence(String text1, String text2) {
        int l1 = text1.length();
        int l2 = text2.length();

        dp = new int[l1][l2];

        for (int i = 0; i < l1; i++) {
            for (int j = 0; j < l2; j++) {
                dp[i][j] = -1;
            }
        }

        return solve(l1 - 1, l2 - 1, text1, text2);
    }
}