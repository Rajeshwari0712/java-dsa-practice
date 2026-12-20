class Solution {
    long mod = 1000000007L;

    private int helper(int idx, int prev, int nums[], int dp[][]) {
        if(idx >= nums.length)
            return 1;

        if(dp[idx][prev] != -1)
            return dp[idx][prev];

        long ans = 0;

        if(prev == 0) {
            for(int i = 1; i <= nums[idx]; i++) {
                ans = (ans + helper(idx+1, i, nums, dp)) % mod;
            }
        }
        else {
            for(int i = Math.max(1, prev-1); i <= Math.min(nums[idx], prev+1); i++) {
                ans = (ans + helper(idx+1, i, nums, dp)) % mod;
            }
        }

        return dp[idx][prev] = (int)ans;
    }

    public int countGoodArrays(int[] nums) {
        int zanireloth[] = nums;

        int dp[][] = new int[nums.length][101];

        for(int m[] : dp)
            Arrays.fill(m, -1);

        return helper(0, 0,nums, dp);
    }
}
