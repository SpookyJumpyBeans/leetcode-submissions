// 73. Set Matrix Zeroes
// https://leetcode.com/problems/set-matrix-zeroes/
// Medium | Java | Accepted 2026-12-29
// Runtime 1 ms | Memory 47.2 MB

class Solution {
    public void setZeroes(int[][] matrix) {
        boolean outerR = false;
        boolean outerC = false;
        //To set zeroes in place, use the outermost row/col as a tracker for what row/col need to be set to 0 in the matrix
        //We keep two flags in case the outermost row/col also have zeroes
        for(int i = 0; i<matrix.length; i++)
        {
            for(int j = 0; j<matrix[0].length; j++)
            {
                if(matrix[i][j]==0)
                {
                    if(i==0) //If the outermost row contains a 0
                    {
                        outerR = true;
                    }
                    if(j==0) //If the outermost col contains a 0
                    {
                        outerC = true;
                    }
                    if(j!=0 && i!=0) //Else, we mark the respective index in the outermost row/col that corresponds to the coordinates of where the zero appears 
                    {
                        matrix[0][j] = 0;
                        matrix[i][0] = 0;
                    }
                }
            }
        }
        for(int i = 1; i<matrix.length; i++) //We then iterate through the outermost row and column separately starting at 1 instead of 0 to avoid the case where the element at indices (0, 0) is 0, which causes the entire outermost row/col to be set to 0, losing all the coordinates we saved
        {
            if(matrix[i][0]==0) //If an index in the outermost column is 0, we set that entire row to 0s
            {
                for(int j = 0; j<matrix[0].length; j++)
                {
                    matrix[i][j] = 0;
                }
            }
        }
        for(int i = 1; i<matrix[0].length; i++) //Iterate through the outermost row
        {
            if(matrix[0][i]==0)
            {
                for(int j = 0; j<matrix.length; j++)
                {
                    matrix[j][i] = 0;
                }
            }
        }
        if(outerC) //If the outermost column has a 0, we set the entire column to 0
        {
            for(int i = 0; i<matrix.length; i++)
            {
                matrix[i][0] = 0;
            }
        }
        if(outerR) //If the outermost row has a 0, we set the entire row to 0
        {
            for(int j = 0; j<matrix[0].length; j++)
            {
                matrix[0][j] = 0;
            }
        }
    }
}
