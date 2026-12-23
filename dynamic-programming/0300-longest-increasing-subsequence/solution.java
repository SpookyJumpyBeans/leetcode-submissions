// 300. Longest Increasing Subsequence
// https://leetcode.com/problems/longest-increasing-subsequence/
// Medium | Java | Accepted 2026-12-22
// Runtime 66 ms | Memory 45.9 MB

class Solution {
    int[] dp;
    public int lengthOfLIS(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return recurse(nums, 0, Integer.MIN_VALUE);
    }

    public int recurse(int[] nums, int ind, int prev)
    {
        if(ind>=nums.length)
        {
            return 0;
        }
        if(dp[ind]!=-1)
        {
            return dp[ind];
        }
        int max = 0;
        for(int i = ind; i<nums.length; i++)
        {
            if(nums[i]>prev)
            {
                max = Math.max(max, 1 + recurse(nums, i+1, nums[i]));
            }
        }
        return dp[ind] = max;
    }
}
