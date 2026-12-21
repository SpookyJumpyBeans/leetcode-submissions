// 1004. Max Consecutive Ones III
// https://leetcode.com/problems/max-consecutive-ones-iii/
// Medium | Java | Accepted 2026-12-19
// Runtime 4 ms | Memory 54.3 MB

class Solution {
    public int longestOnes(int[] nums, int k) {
        if(k==0)
        {
            int max = 0;
            int curr = 0;
            for(int i = 0; i<nums.length; i++)
            {
                if(nums[i]==0)
                {
                    max = Math.max(curr, max);
                    curr = 0;
                }
                else
                {
                    curr++;
                }
            }
            return Math.max(curr, max);
        }
        int p1 = 0;
        int p2 = 0;
        int temp = k;
        int max = 0;
        while(p2<nums.length)
        {
            if(nums[p2]==1)
            {            
                max = Math.max(p2-p1+1, max);
            }
           if(nums[p2]==0)
           {
                max = Math.max(p2-p1, max);
                temp--;
                if(temp==-1)
                {
                    while(p1<p2 && temp==-1)
                    {
                        if(nums[p1]==0)
                        {
                            temp++;
                        }
                        p1++;
                    }
                }
           }
           p2++;
        }
        return Math.max(p2-p1, max);
    }
}
