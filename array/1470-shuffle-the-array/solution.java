// 1470. Shuffle the Array
// https://leetcode.com/problems/shuffle-the-array/
// Easy | Java | Accepted 2026-12-29
// Runtime 0 ms | Memory 46 MB

class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[2*n];
        int p1 = 0;
        int p2 = n;
        for(int i = 0; i<2*n; i+=2)
        {
            ans[i] = nums[p1];
            ans[i+1] = nums[p2];
            p1++;
            p2++;
        }
        return ans;
    }
}
