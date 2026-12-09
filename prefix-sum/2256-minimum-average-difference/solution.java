// 2256. Minimum Average Difference
// https://leetcode.com/problems/minimum-average-difference/
// Medium | Java | Accepted 2026-12-08
// Runtime 7 ms | Memory 91.2 MB

class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] prefix = new long[nums.length+1]; //Calculate the prefix sum
        for(int i = 0; i<nums.length; i++)
        {
            prefix[i+1] = prefix[i]+nums[i];
        }
        long min = Integer.MAX_VALUE;
        int ind = -1;
        for(int i = 0; i<nums.length; i++)
        {
            long first = prefix[i+1]/(i+1);
            long last = i==nums.length-1 ? 0 : (prefix[nums.length] - prefix[i+1])/(nums.length-i-1);
            //Find the average difference using prefix array
            if(Math.abs(first-last)<min)
            {
                min = Math.abs(first-last);
                ind = i;
            }
        }
        return ind;
    }
}
