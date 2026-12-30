// 1523. Count Odd Numbers in an Interval Range
// https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/
// Easy | Java | Accepted 2026-12-29
// Runtime 0 ms | Memory 41.6 MB

class Solution {
    public int countOdds(int low, int high) {
        if(low==high)
        {
            return low%2==0 ? 0 : 1;
        }
        if(low%2==0 && high%2==0)
        {
            return (high-low-1)/2+1;
        }
        if(low%2!=0 && high%2!=0)
        {
            return (high-low-1)/2+2;
        }
        return (high-low-1)/2+1;
    }
}
