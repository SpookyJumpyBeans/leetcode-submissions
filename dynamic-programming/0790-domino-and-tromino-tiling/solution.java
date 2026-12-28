// 790. Domino and Tromino Tiling
// https://leetcode.com/problems/domino-and-tromino-tiling/
// Medium | Java | Accepted 2026-12-27
// Runtime 1 ms | Memory 42.3 MB

class Solution {
    int[][] dp;
    public int numTilings(int n) {
        dp = new int[n+1][2];
        for(int[] d : dp)
        {
            Arrays.fill(d, -1);
        }
        return recurse(0, 0, n);
    }
    
    public int recurse(int curr, int full, int n)
    {
        if(curr==n)
        {
            return full == 0 ? 1 : 0;
        }
        if(curr>n)
        {
            return 0;
        }
        if(dp[curr][full]!=-1)
        {
            return dp[curr][full];
        }
        long total = 0;
        if(full==0) //No domino sticking out from 0 to curr-1
        {
            //Add a vertical domino
            total += recurse(curr+1, 0, n);
            //Add two horizontal dominoes
            total += recurse(curr+2, 0, n);
            //Add a tromino
            //Since we don't differentiate whether the top/bottom row is where the extra bit sticks out, we multiply by 2 to account for all cases
            total += 2 * recurse(curr+1, 1, n);
        }
        if(full==1)
        {
            //Add a horizontal domino
            total += recurse(curr+1, 1, n);
            //Add a tromino
            total += recurse(curr+2, 0, n);
        }
        return dp[curr][full] = (int) (total % 1000000007);
    }
}
