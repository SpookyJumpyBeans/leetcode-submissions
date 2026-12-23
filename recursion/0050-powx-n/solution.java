// 50. Pow(x, n)
// https://leetcode.com/problems/powx-n/
// Medium | Java | Accepted 2026-12-22
// Runtime 1 ms | Memory 47.8 MB

class Solution {
    public double myPow(double x, int n) {
        // Base case: any number raised to the power of 0 is 1
        if (n == 0) return 1.0;

        // Use long to prevent integer overflow when n = Integer.MIN_VALUE (-2^31),
        // since negating -2147483648 exceeds Integer.MAX_VALUE (2147483647)
        long N = n;
        if (N < 0) {
            N *= -1;
        }

        // Accumulator for our final answer. Throughout the loop, the invariant
        // (result * x^N) always equals the original x^|n|.
        double result = 1.0;

        // Binary exponentiation (exponentiation by squaring) in O(log |n|) time
        while (N > 0) {
            // If N is odd, we can't split the exponent evenly in half.
            // Peel off one factor of the current base 'x' into 'result' so the
            // remaining exponent is even. On the final pass (N == 1), this dumps
            // the accumulated squared base into 'result'.
            if (N % 2 == 1) {
                result *= x;
            }

            // Square the base (x -> x^2 -> x^4 -> x^8) and halve the exponent
            x *= x;
            N /= 2;
        }

        // Invert at the very end if the original exponent was negative (x^-n = 1 / x^n).
        // Doing this at the end avoids compounding floating-point rounding errors from 1/x.
        return n < 0 ? 1.0 / result : result;
    }
}
