// 1493. Longest Subarray of 1's After Deleting One Element
// https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/
// Medium | Java | Accepted 2026-12-27
// Runtime 3 ms | Memory 72.5 MB

class Solution {
    public int longestSubarray(int[] nums) {
        int left = 0;
        int right = 0;
        int numZeros = 0;
        int max = 0;
        while(right<nums.length)
        {
            if(nums[right]==0)
            {
                numZeros++;
            }
            while(numZeros>1)
            {
                if(nums[left]==0)
                {
                    numZeros--;
                }
                left++;
            }
            max = Math.max(max, right-left);
            right++;
        }
        return max;
    }
}
