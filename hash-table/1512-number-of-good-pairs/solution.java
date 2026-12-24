// 1512. Number of Good Pairs
// https://leetcode.com/problems/number-of-good-pairs/
// Easy | Java | Accepted 2026-12-23
// Runtime 1 ms | Memory 42.5 MB

class Solution {
    public int numIdenticalPairs(int[] nums) {
        int count = 0;
        for(int i = 0; i<nums.length; i++)
        {
            for(int j = i+1; j<nums.length; j++)
            {
                if(nums[i]==nums[j])
                {
                    count++;
                }
            }
        }
        return count;
    }
}
