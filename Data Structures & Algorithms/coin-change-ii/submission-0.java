class Solution {
    public int change(int amount, int[] coins) {
int[][] dp = new int[coins.length][amount + 1];
        for (int[] row : dp) {
    Arrays.fill(row, -1);
}

        return helper(dp, 0, coins, amount, 0);
        
    }

    public int helper(int[][] dp, int i, int[] coins, int amount, int curr) {
                if (curr == amount) {
            return 1;
        } 

        if (i >= coins.length || curr > amount) {
            return 0;
        }

        if (dp[i][curr] != -1) {
            return dp[i][curr];
        }

        dp[i][curr] = helper(dp, i, coins, amount, curr + coins[i]) + helper(dp, i+1, coins, amount, curr);

        return dp[i][curr];
    }
}
