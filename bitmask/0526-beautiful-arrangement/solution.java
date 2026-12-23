// 526. Beautiful Arrangement
// https://leetcode.com/problems/beautiful-arrangement/
// Medium | Java | Accepted 2026-12-22
// Runtime 47 ms | Memory 41.6 MB

class Solution {
    int count = 0;
    boolean[] used;
    public int countArrangement(int n) {
        //Backtracking 
        //Since the constraints are small, simulate every permutation possible of 1 to n and check if each step is beautiful
        used = new boolean[n]; //Since this is a permutation, we need to keep track of already used values
        recurse(1, n); //Start with index 1 and go all the way to index n
        return count;
    }

    public void recurse(int i, int n)
    { 
        if(i>n) //If we successfully reach the end of the array, we've constructed a beautiful arrangement
        //Increment count and return
        {
            count++;
            return;
        }
        for(int j = 1; j<=n; j++) //Try candidate values from 1 to n
        {
            if(used[j-1]) //If already used continue
            {
                continue;
            }
            if(j%i==0 || i%j==0) //If either j%i == 0 or i%j == 0, this index i has a beautiful value in place
            {
                used[j-1] = true; //Temporarily mark j as used 
                recurse(i+1, n); //Go to the next index
                used[j-1] = false; //Backtrack
            }
        }
    }
}
