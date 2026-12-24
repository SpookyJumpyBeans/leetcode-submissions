// 231. Power of Two
// https://leetcode.com/problems/power-of-two/
// Easy | Java | Accepted 2026-12-23
// Runtime 1 ms | Memory 42.3 MB

class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n<1)
        {
            return false;
        }
        while(n%2==0)
        {
            n/=2;
        }
        return n==1;
    }
}
