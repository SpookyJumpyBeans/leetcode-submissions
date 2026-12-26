// 2352. Equal Row and Column Pairs
// https://leetcode.com/problems/equal-row-and-column-pairs/
// Medium | Java | Accepted 2026-12-25
// Runtime 32 ms | Memory 49.7 MB

class Solution {
    public int equalPairs(int[][] grid) {
        int count = 0;
        for(int i = 0; i<grid.length; i++)
        {
            int[] temp = grid[i];
            for(int j = 0; j<grid[0].length; j++)
            {
                boolean flag = false;
                for(int k = 0; k<grid.length; k++)
                {
                    if(grid[k][j]!=grid[i][k])
                    {
                        flag = true;
                        break;
                    }
                }
                if(!flag)
                {
                    count++;
                }
            }
        }
        return count;
    }
}
