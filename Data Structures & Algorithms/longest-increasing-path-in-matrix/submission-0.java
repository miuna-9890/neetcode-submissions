class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int[][] dp = new int[matrix.length][matrix[0].length];

        for (int[] arr: dp) {
            Arrays.fill(arr, -1);
        }

        int globalMax = 1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                globalMax = Math.max(globalMax, helper(dp, matrix, i, j));
            }
        }
        return globalMax; 
        
    }

    public int helper(int[][] dp, int[][] matrix, int i, int j) {
        if (i < 0 || i >= matrix.length || j < 0 || j >= matrix[0].length) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        dp[i][j] = 1;
        int max = 1;

        if ((j > 0) && (matrix[i][j-1] > matrix[i][j])) {
            max = Math.max(max, 1 + helper(dp, matrix, i, j - 1));
        }
        if ((j < matrix[0].length - 1) && (matrix[i][j+1] > matrix[i][j])) {
            max = Math.max(max, 1 + helper(dp, matrix, i, j + 1));
        }
        if ((i > 0) && (matrix[i-1][j] > matrix[i][j])) {
            max = Math.max(max,  1 + helper(dp, matrix, i - 1, j));
        }
        if ((i < matrix.length - 1) && (matrix[i + 1][j] > matrix[i][j])) {
            max = Math.max(max,  1 + helper(dp, matrix, i+1, j));
        }

        dp[i][j] = max;

        return dp[i][j];
    }
}
