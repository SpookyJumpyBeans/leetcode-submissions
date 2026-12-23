// 1011. Capacity To Ship Packages Within D Days
// https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/
// Medium | Java | Accepted 2026-12-23
// Runtime 11 ms | Memory 49.9 MB

class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l = 0;
        int r = 0;
        for(int i : weights)
        {
            l = Math.max(i, l);
            r+=i;
        }
        int ans = 0;
        while(l<=r)
        {
            int capacity = l + (r-l)/2;
            if(willWork(capacity, weights, days))
            {
                ans = capacity;
                r = capacity-1;
            }
            else
            {
                l = capacity+1;
            }
        }
        return ans;
    }

    public boolean willWork(int capacity, int[] weights, int days)
    {
        int start = 0;
        int numDays = 1;
        int cap = 0;
        while(start<weights.length)
        {
            if(cap+weights[start]>capacity)
            {
                numDays++;
                cap = 0;
            }
            cap+=weights[start];
            start++;
        }
        return numDays<=days;
    }
}
