// 3872. Longest Arithmetic Sequence After Changing At Most One Element
// https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
// Medium | Java | Accepted 2026-12-17
// Runtime 19 ms | Memory 161.7 MB

class Solution {
        int[] left;
        int[] right;
    public int longestArithmetic(int[] nums) {
        // For longest subarray after changing one element
        // Make a prefix/suffix array using a for loop
        // Go through every position and see if you can either bridge 2 subarrays or just increase the length of one
        left = new int[nums.length];
        right = new int[nums.length];
        left[0] = 1;
        left[1] = 2;
        int n = nums.length;
        for(int i = 2; i<n; i++) // Need 3 elements to determine if the arithmetic sequence continues
        {
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2])
            {
                left[i] = left[i-1]+1;
            }
            else // Default is 2
            {
                left[i] = 2;
            }
        }
        right[nums.length-1] = 1;
        right[nums.length-2] = 2;
        for(int i = nums.length-3; i>=0; i--) // Do the same for the suffix array
        {
            if(nums[i+1]-nums[i] == nums[i+2]-nums[i+1])
            {
                right[i] = right[i+1] + 1;
            }
            else
            {
                right[i] = 2;
            }
        }
        int max = 0;
        for(int i = 0; i<n; i++)
        {
            // 4 Edge cases
            if(i==0) // If i = 0, we can only extend the suffix starting at 1
            {
                max = Math.max(max, right[i+1]+1);
            }
            else if(i==n-1) // If i = n-1, we can only extend the prefix ending at n-2
            {
                max = Math.max(max, left[i-1]+1);
            }
            else if(i==1) // If i = 1, we can only bridge the left element (index 0) and the longest sequence starting at index 2
            {
                int diffR = nums[i+1] - nums[i+2];
                if(nums[i+1]+2*diffR == nums[i-1]) // Check if we can bridge by taking the right-to-left difference of the right subarray and seeing if the element to the right + 2 * diffR equals the element to the left
                {
                    max = Math.max(max, left[i-1] + right[i+1] + 1);
                }
                max = Math.max(max, right[i+1]+1);
            }
            else if(i==n-2) // Same idea for n-2
            {
                int diffL = nums[i-1] - nums[i-2];
                if(nums[i-1]+2*diffL==nums[i+1])
                {
                    max = Math.max(max, left[i-1] + right[i+1] + 1);
                }
                max = Math.max(max, left[i-1]+1);
            }
            else
            { 
                // If we are in the middle of the array
                int diffL = nums[i-1] - nums[i-2];
                int diffR = nums[i+1] - nums[i+2];
                if(nums[i-1]+2*diffL==nums[i+1] && nums[i+1]+2*diffR == nums[i-1]) // We can bridge both sides if the step sizes are opposites (diffL == -diffR) and the ends (nums[i-1] and nums[i+1]) are 2 differences apart
                {
                    max = Math.max(max, left[i-1] + right[i+1] + 1);
                }
                else if(nums[i-1]+2*diffL==nums[i+1]) // If the element to the right is 2 * diffL away from nums[i-1], we can extend the left subarray by 2 (nums[i] and nums[i+1])
                {
                    max = Math.max(max, left[i-1]+2);
                }
                else if(nums[i+1]+2*diffR == nums[i-1]) // Other side's case: nums[i-1] is 2 * diffR away from nums[i+1], extending the right subarray by 2
                {
                    max = Math.max(max, right[i+1]+2);
                }
                // If neither side can be bridged, we just choose the longer subarray after extending each side by 1
                max = Math.max(max, Math.max(left[i-1]+1, right[i+1]+1));
            }
        }
        return max;
    }

   
}
