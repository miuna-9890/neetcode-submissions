class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }

        int[][] dp = new int[s1.length() + 1][s2.length() + 1];

        for (int[] arr: dp) {
            Arrays.fill(arr, -1);
        }


        return helper(0, 0, s1, s2, s3, dp) == 1 ? true : false;
    }

    public int helper( int i, int j, String s1, String s2, String s3, int[][] dp) {
        if (i == s1.length() && j == s2.length()) {
            return 1;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        dp[i][j] = 0;
        int a = 0;
        int b = 0;

        if (i < s1.length() && (s3.charAt(i + j) == s1.charAt(i))) {
            a = helper(i + 1, j, s1, s2, s3, dp);
        }

        if (j < s2.length() && (s3.charAt(i + j) == s2.charAt(j))) {
            b = helper(i, j+1, s1, s2, s3, dp);
        }

        dp[i][j] = (a == 1 || b == 1) ? 1 : 0;

        return dp[i][j];

    }
}
