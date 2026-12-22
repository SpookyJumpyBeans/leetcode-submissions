// 34. Find First and Last Position of Element in Sorted Array
// https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
// Medium | Java | Accepted 2026-12-21
// Runtime 0 ms | Memory 47.5 MB

class Solution {
    public int[] searchRange(int[] nums, int target) {
        //Binary search
        //For finding the first position of an element
        //We want to decrease the right boundary
        //For finding the last position of an element
        //We want to increase the left boundary
        int min = -1;
        int max = -1;
        int l = 0;
        int r = nums.length-1;
        while(l<=r)
        {
            int targ = l + (r-l)/2;
            if(nums[targ]==target) //If we find the target
            {
                min = targ; //Save the index to min
                r = targ-1; //Decrease the right boundary to try to find a smaller index that stores the target
            }
            if(nums[targ]>target)
            {
                r = targ-1;
            }
            if(nums[targ]<target)
            {
                l = targ+1;
            }
        }
        l = 0;
        r = nums.length-1;
        while(l<=r)
        {
            int targ = l + (r-l)/2; //Do the opposite for the max occurrence
            if(nums[targ]==target)
            {
                max = targ;
                l = targ+1; //Increase the left boundary
            }
            if(nums[targ]>target)
            {
                r = targ-1;
            }
            if(nums[targ]<target)
            {
                l = targ+1;
            }
        }
        return new int[]{min, max};
    }
}
