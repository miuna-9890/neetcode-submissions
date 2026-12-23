class Solution {
    public int numDistinct(String s, String t) {

        int[][] dp = new int[s.length()][t.length()];

        for (int[] arr: dp) {
            Arrays.fill(arr, -1);
        }

        return helper(s, t, 0, 0, dp);
        
    }

    public int helper(String s, String t, int i, int j, int[][] arr) {
        if (j == t.length()) {
            return 1;
        }

        if (i == s.length()) {
                return 0;
            }

        if (arr[i][j] != -1) {
            return arr[i][j];
        }

        if (s.charAt(i) == t.charAt(j)) {
            arr[i][j] = helper(s, t, i+1, j+1, arr) + helper(s, t, i+1, j, arr);
        } else {
            arr[i][j] = helper(s, t, i+1, j, arr);
        }

        return arr[i][j];

    }
}
