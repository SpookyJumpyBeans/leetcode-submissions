// 137. Single Number II
// https://leetcode.com/problems/single-number-ii/
// Medium | Java | Accepted 2026-12-21
// Runtime 11 ms | Memory 46.5 MB

class Solution {
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);
        //Sort the array so all repeating elements are next to each other
        //Examine groups of 3 
        //If one element differs, then that's the element that appears once
        for(int i = 0; i<nums.length-3; i+=3)
        {
            if(nums[i]==nums[i+1] && nums[i+1]!=nums[i+2])
            {
                return nums[i+2];
            }
            if(nums[i+1]==nums[i+2] && nums[i]!=nums[i+1])
            {
                return nums[i];
            }
            if(nums[i]==nums[i+2] && nums[i]!=nums[i+1])
            {
                return nums[i+1];
            }
        }
        return nums[nums.length-1]; //If we examine the whole array and get to the end without finding the target elemetn, the last element in the array is the odd one out
    }
}
