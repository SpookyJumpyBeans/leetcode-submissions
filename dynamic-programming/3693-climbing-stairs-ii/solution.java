// 3693. Climbing Stairs II
// https://leetcode.com/problems/climbing-stairs-ii/
// Medium | Java | Accepted 2026-12-03
// Runtime 59 ms | Memory 130.2 MB

class Solution {
    int[] dp;
    public int climbStairs(int n, int[] costs) {
        dp = new int[n];
        Arrays.fill(dp, -1);
        return recurse(costs, 0);
    }
    
    public int recurse(int[] costs, int ind)
    {
        if(ind>=costs.length)
        {
            return 0;
        }
        if(dp[ind]!=-1)
        {
            return dp[ind];
        }
        int min = Integer.MAX_VALUE;
        if(ind+1<=costs.length)
        {
            min = Math.min(min, recurse(costs, ind+1) + costs[ind] + 1);
        }
        if(ind+2<=costs.length)
        {
            min = Math.min(min, recurse(costs, ind+2) + costs[ind+1] + 4);
        }
        if(ind+3<=costs.length)
        {
            min = Math.min(min, recurse(costs, ind+3) + costs[ind+2] + 9);
        }
        return dp[ind] = min;
    }
}
