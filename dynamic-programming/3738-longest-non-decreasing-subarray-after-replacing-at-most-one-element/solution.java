// 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
// https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/
// Medium | Java | Accepted 2026-12-16
// Runtime 72 ms | Memory 125.9 MB

class Solution {
    int[] leftDP;
    int[] rightDP;
    public int longestSubarray(int[] nums) {
        if(nums.length==1)
        {
            return 1;
        }
        leftDP = new int[nums.length];
        rightDP = new int[nums.length];
        Arrays.fill(leftDP, -1);
        Arrays.fill(rightDP, -1);
        //Calculate prefix and suffix arrays
        //leftDP represents the longest subarray ending explicitly at index i
        //rightDP represents the longest subarray starting explicity at index i
        //Once you calculate these 2 arrays, we can test at every index whether we can bridge two subarrays or extend a left/right subarray
        recurseL(nums, nums.length-1);
        recurseR(nums, 0);
        int max = 0;
        for(int i = 0; i<nums.length; i++)
        {
            if(i==0) //If i == 0, we can only increase a right subarray
            {
                max = Math.max(max, rightDP[i+1]+1);
                continue;
            }
            if(i==nums.length-1) //If i == nums.length-1, we can only increase a left subarray
            {
                max = Math.max(max, leftDP[i-1]+1);
                continue;
            }
            if(nums[i-1]<=nums[i+1]) //If nums[i-1] <= nums[i+1], we can bridge the two subarrays ending at i-1 and beginning at i+1
            {
                max = Math.max(max, leftDP[i-1] + rightDP[i+1]+1);
            }
            else //Else, just see whether the right or left subarray is longer
            {
                max = Math.max(max, Math.max(leftDP[i-1]+1, rightDP[i+1]+1));
            }
        }
       return max;
    }

    public int recurseL(int[] nums, int ind)
    {
        if(ind<0)
        {
            return 0;
        }
        int prev = recurseL(nums, ind-1);
        if(ind-1>=0 && nums[ind-1]<=nums[ind])
        {
        
            return leftDP[ind] = prev+1;
        }
        return leftDP[ind] = 1;

    }
    public int recurseR(int[] nums, int ind)
    {
        if(ind>=nums.length)
        {
            return 0;
        }
        int next = recurseR(nums, ind+1);
        if(ind+1<nums.length && nums[ind+1]>=nums[ind])
        {
            return rightDP[ind] = next+1;
        }
        return rightDP[ind] = 1;
    }
}
