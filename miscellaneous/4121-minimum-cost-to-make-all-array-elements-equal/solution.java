// 4121. Minimum Cost to Make All Array Elements Equal
// https://leetcode.com/problems/minimum-cost-to-make-all-array-elements-equal/
// Medium | Java | Accepted 2026-12-21
// Runtime 5 ms | Memory 152.5 MB

class Solution {
    public long minCost(int[] nums) {
        int p1 = 0;
        int p2 = 0;
        long cost = Long.MAX_VALUE;
        //We want to find blocks of all the same elements and then calculate the cost to make the elements to the left/right of the block equal to the element in the block
        while(p2<nums.length)
        {
            while(p2<nums.length && nums[p2]==nums[p1]) //Find the start and end indices of a block of similar elements
            {
                p2++;
            }
            if((p1 != 0 || p2 != 1) && p1!=nums.length-1) //If the block isn't a single element that's at i = 0 or i = n-1, we can calculate the cost to make all other elements equal to this block's element
            {
                long left = (long) p1 * nums[p1];
                long right = (long)(nums.length-p2)*nums[p2-1];
                cost = Math.min(cost, left+right); 
            }
            p1 = p2; //Set p1 = p2 to find the next block of equal elements
        } 
        return cost;
    }
}
