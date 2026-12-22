// 305. Number of Islands II
// https://leetcode.com/problems/number-of-islands-ii/
// Hard | Java | Accepted 2026-12-21
// Runtime 10 ms | Memory 47.8 MB

class Solution {
    int[] parents;
    int[] size;
    int count = 0;
    public List<Integer> numIslands2(int m, int n, int[][] positions) {
        //Union find
        //For every cell we make a 1
        //Run a union on all its neighboring cells
        //Condense a 2D indices into a 1D key using r * n + c
        //This generates a key between 0 and m * n - 1
        parents = new int[m*n];
        size = new int[m*n];
        int[][] grid = new int[m][n];
        int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        List<Integer> counts = new ArrayList<>();
        for(int[] p : positions)
        {
            int id = p[0] * n + p[1]; //Calculate the id of this cell
            if(grid[p[0]][p[1]]==1) //If this is a repeat cell, then add the global count to the list and continue
            {
                counts.add(count);
                continue;
            }
            parents[id] = id; //Set the parent of this cell to itself initially
            size[id] = 1; //Set its size to 1
            count++; //We assume this cell isn't adjacent to any others intially by incrementing count
            grid[p[0]][p[1]] = 1; //Edit the grid to reflect this change
            for(int[] d : dir)
            {
                //Go in all 4 directions and union with the neighbors
                int x = p[0] + d[0];
                int y = p[1] + d[1];
                int nid = x*n + y; //Calculate the id for the neighboring cells
                if(x>=0 && y>=0 && x<m && y<n && grid[x][y]==1) //If the neighboring cells are also 1 
                {
                    union(id, nid); //Union the current cell's id with the neighboring cell's id
                }
            }
            counts.add(count); //Add the count every time
        }
        return counts;
    }

    public int find(int id) //Finds the parent id of a group
    {
        if(parents[id]==id)
        {
            return id;
        }
        return parents[id] = find(parents[id]);
    }
    public void union(int id, int nid)
    {
        int g1 = find(id); //Get the parents of the current cell and its neighbor
        int g2 = find(nid);
        if(g1==g2) //If the two parents are equal, then the two cells are in the same group
        {
            return;
        }
        if(size[g1]<size[g2]) //Else, we merge the smaller group into the larger one
        {
            int temp = g1;
            g1 = g2;
            g2 = temp;
        } 
        count--; //Merging makes 2 groups into 1, so decrement the count
        parents[g2] = g1;
        size[g1] += size[g2];
    }
}
