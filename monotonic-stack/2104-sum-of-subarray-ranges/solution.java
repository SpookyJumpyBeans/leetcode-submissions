// 2104. Sum of Subarray Ranges
// https://leetcode.com/problems/sum-of-subarray-ranges/
// Medium | Java | Accepted 2026-12-20
// Runtime 20 ms | Memory 45.8 MB

class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0; 
        for(int i = 0; i<nums.length; i++)
        {
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            //Since we are getting every subarray
            //The first element of the starting point (i) will always have the same max/min
            //After we expand the end point (j), we can track whether the additional element we add changes the max/min of the previous subarray
            //Every subarray's max/min is either the previous subarray's max/min or a new max/min determined by the new nums[j] being added to the subarray
            for(int j = i; j<nums.length; j++)
            {
                if(j==i)
                {
                    max = nums[j];
                    min = nums[j];
                    continue;
                }
                max = Math.max(nums[j], max);
                min = Math.min(nums[j], min);
                sum+=(max-min);
            }
        }
        return sum;
    }
}
