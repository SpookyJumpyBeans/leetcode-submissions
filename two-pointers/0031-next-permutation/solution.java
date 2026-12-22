// 31. Next Permutation
// https://leetcode.com/problems/next-permutation/
// Medium | Java | Accepted 2026-12-21
// Runtime 1 ms | Memory 43.7 MB

class Solution {
    public void nextPermutation(int[] nums) {
        //Use this algorithm
        //https://en.wikipedia.org/wiki/Permutation#Generation_in_lexicographic_order
       int p1 = -1;
       int p2 = -1;
        for(int i = 0; i<nums.length-1; i++)
        {
            if(nums[i]<nums[i+1])
            {
                p1 = i;
            }
        }
        if(p1==-1)
        {
            int p3 = 0;
            int p4 = nums.length-1;
            while(p3<=p4)
            {
                int temp = nums[p3];
                nums[p3] = nums[p4];
                nums[p4] = temp;
                p3++;
                p4--;
            }
            return;
        }
        for(int i = p1+1; i<nums.length; i++)
        {
            if(nums[i]>nums[p1])
            {
                p2 = i;
            }
        }
        int temp = nums[p1];
        nums[p1] = nums[p2];
        nums[p2] = temp;
        int p3 = p1+1;
        int p4 = nums.length-1;
        while(p3<=p4)
        {
            temp = nums[p3];
            nums[p3] = nums[p4];
            nums[p4] = temp;
            p3++;
            p4--;
        }
    }
}
