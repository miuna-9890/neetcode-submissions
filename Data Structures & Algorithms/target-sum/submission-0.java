class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        HashMap<String, Integer> dp = new HashMap<>();

        return helper(dp, nums, 0, 0, target);
        
    }

    public int helper(HashMap<String, Integer> dp, int[] nums, int curr, int i, int target) {
        if (i == nums.length) {
    return curr == target ? 1 : 0;
}

        String key = i + "," + curr;
        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        dp.put(key, helper(dp, nums, curr - nums[i], i+1, target) 
        + helper(dp, nums, curr + nums[i], i+1, target));

        return dp.get(key);
    }
}
