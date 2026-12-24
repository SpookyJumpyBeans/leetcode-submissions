// 75. Sort Colors
// https://leetcode.com/problems/sort-colors/
// Medium | Java | Accepted 2026-12-23
// Runtime 0 ms | Memory 42.9 MB

class Solution {
    public void sortColors(int[] nums) {
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;
        for(int i : nums)
        {
            if(i==0)
            {
                count0++;
            }
            if(i==1)
            {
                count1++;
            }
            if(i==2)
            {
                count2++;
            }
        }
        int ind = 0;
        while(count0-->0)
        {
            nums[ind] = 0;
            ind++;
        }
        while(count1-->0)
        {
            nums[ind] = 1;
            ind++;
        }
        while(count2-->0)
        {
            nums[ind] = 2;
            ind++;
        }
    }
}
