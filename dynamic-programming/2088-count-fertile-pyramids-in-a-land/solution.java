// 2088. Count Fertile Pyramids in a Land
// https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
// Hard | Java | Accepted 2026-12-14
// Runtime 33 ms | Memory 67.4 MB

class Solution {
    int[][] dp;
    public int countPyramids(int[][] grid) {
        dp = new int[grid.length][grid[0].length];
        for(int[] d : dp)
        {
            Arrays.fill(d, -1);
        }      
        int count = 0;
        for(int i = 0; i<grid.length; i++)
        {
            for(int j = 0; j<grid[0].length; j++)
            {
                if(grid[i][j]==1)
                {
                    count+=Math.max(0, recurse(i, j, grid)-1);
                }
            }
        }
        int p1 = 0;
        int p2 = grid.length-1;
        while(p1<=p2)
        {
            int[] copy = Arrays.copyOf(grid[p1], grid[0].length);
            grid[p1] = grid[p2];
            grid[p2] = copy;
            p1++;
            p2--;
        }
        for(int[] d : dp)
        {
            Arrays.fill(d, -1);
        }      
        for(int i = 0; i<grid.length; i++)
        {
            for(int j = 0; j<grid[0].length; j++)
            {
                if(grid[i][j]==1)
                {
                    count+=Math.max(0, recurse(i, j, grid)-1);
                }
            }
        }
        return count;
    }

    public int recurse(int i, int j, int[][] grid)
    {
        if(i<0 || j<0 || i>=dp.length || j>=dp[0].length)
        {
            return 0;
        }
        if(grid[i][j]!=1)
        {   
            return 0;
        }
        if(dp[i][j]!=-1)
        {
            return dp[i][j];
        }
        int below = 1 + recurse(i+1, j, grid);
        int left = 1 + recurse(i+1, j-1, grid);
        int right = 1 + recurse(i+1, j+1, grid);
        return dp[i][j] = below == left && left == right ? below : Math.min(below, Math.min(left, right));
    }
}
