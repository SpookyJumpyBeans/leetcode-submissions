// 3500. Minimum Cost to Divide Array Into Subarrays
// https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/
// Hard | Java | Accepted 2026-12-19
// Runtime 77 ms | Memory 46.4 MB

class Solution {
    long[] dp;
    long[] costPref;
    long[] numPref;
    public long minimumCost(int[] nums, int[] cost, int k) {
        dp = new long[nums.length];
        Arrays.fill(dp, -1);
        costPref = new long[cost.length+1];
        numPref = new long[nums.length+1];
        for(int i = 1; i<costPref.length; i++)
        {
            costPref[i] = (long)costPref[i-1]+cost[i-1];
            numPref[i] = (long)numPref[i-1]+nums[i-1];
        }
        return recurse(nums, cost, k, 0);
    }
    
    public long recurse(int[] n, int[] c, int k, int ind)
    {
        if(ind>=n.length)
        {
            return 0;
        }
        if(dp[ind]!=-1)
        {
            return dp[ind];
        }
        long best = Long.MAX_VALUE;
        for(int i = ind; i<n.length; i++)
        {
            long subarrayCost = numPref[i+1] * (costPref[i+1] - costPref[ind]) + k * (costPref[n.length]-costPref[ind]);
            best = Math.min(best, subarrayCost + recurse(n, c, k, i+1));
        }   
        return dp[ind] = best;
    }
}
