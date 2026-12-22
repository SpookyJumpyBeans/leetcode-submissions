// 485. Max Consecutive Ones
// https://leetcode.com/problems/max-consecutive-ones/
// Easy | Java | Accepted 2026-12-21
// Runtime 3 ms | Memory 52.1 MB

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int curr = 0;
        for(int num : nums)
        {
            max = Math.max(max, curr);
            if(num==0)
            {
                curr = 0;
            }
            else
            {
                curr++;
            }
        }
        return max = Math.max(max, curr);
    }
}
