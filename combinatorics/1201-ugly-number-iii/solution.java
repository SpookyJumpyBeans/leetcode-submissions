// 1201. Ugly Number III
// https://leetcode.com/problems/ugly-number-iii/
// Medium | Java | Accepted 2026-12-02
// Runtime 0 ms | Memory 41.8 MB

class Solution {
    int a;
    int b; 
    int c;
    long lcmAB;
    long lcmAC;
    long lcmBC;
    long lcmABC;
    public int nthUglyNumber(int n, int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
        lcmAB = lcm(a, b);
        lcmAC = lcm(a, c);
        lcmBC = lcm(b, c);
        lcmABC = lcm(a, b, c);
        int lo = 1;
        int hi = 2_000_000_000;
        int ans = 0;
        while(lo<=hi)
        {
            int x = lo + (hi-lo)/2;
            if(count(x)>=n)
            {
                ans = x;
                hi = x-1;
            }
            else
            {
                lo = x+1;
            }
        }
        return ans;
    }

    public long count(long x)
    {
        return x/a + x/b + x/c - x/lcmAB - x/lcmAC - x/lcmBC + x/lcmABC;
    }

    public long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // LCM of 2 numbers (divides first to avoid overflow)
    public long lcm(long a, long b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs(a / gcd(a, b) * b);
    }

    // Overloaded LCM for 3 numbers
    public long lcm(long a, long b, long c) {
        return lcm(lcm(a, b), c);
    }
}
