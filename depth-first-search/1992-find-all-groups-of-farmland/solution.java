// 1992. Find All Groups of Farmland
// https://leetcode.com/problems/find-all-groups-of-farmland/
// Medium | Java | Accepted 2026-12-15
// Runtime 13 ms | Memory 88.1 MB

class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> temp = new ArrayList<>();
        for(int i = 0; i<land.length; i++)
        {
            for(int j = 0; j<land[0].length; j++)
            {
                if(land[i][j]==1)
                {
                    int r1 = i;
                    int c1 = j;
                    int r2 = 0;
                    int c2 = 0;
                    Queue<int[]> bfs = new ArrayDeque<>();
                    bfs.add(new int[]{i, j});
                    int[][] dir = {{1, 0}, {0, 1}};
                    while(!bfs.isEmpty())
                    {
                        int[] curr = bfs.poll();
                        if(bfs.isEmpty())
                        {
                            r2 = curr[0];
                            c2 = curr[1];
                        }
                        for(int[] d : dir)
                        {
                            int nx = curr[0] + d[0];
                            int ny = curr[1] + d[1];
                            if(nx<land.length && ny<land[0].length && land[nx][ny]==1)
                            {
                                bfs.add(new int[]{nx, ny});
                                land[nx][ny] = 0;
                            }
                        }
                    }
                    temp.add(new int[]{r1, c1, r2, c2});
                }
            }
        }
        int[][] ans = new int[temp.size()][2];
        for(int i = 0; i<temp.size(); i++)
        {
            ans[i] = temp.get(i);
        }
        return ans;
    }
}
