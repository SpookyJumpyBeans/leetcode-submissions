// 152. Maximum Product Subarray
// https://leetcode.com/problems/maximum-product-subarray/
// Medium | Java | Accepted 2026-12-21
// Runtime 3 ms | Memory 46.6 MB

/*
 * Intuition:
 * This is a modified Kadane's algorithm running in O(N) time and O(1) space.
 * Because multiplying by a negative number flips signs, the smallest (most negative)
 * product ending at the previous index can suddenly become the largest product
 * at the current index.
 *
 * At each index i, we strictly track both the maximum and minimum product of a
 * contiguous subarray ENDING at index i. For each new element nums[i], we either:
 *   1. Start a fresh subarray at nums[i] (naturally resets after a 0 or bad prefix).
 *   2. Extend the best/worst subarray ending at i - 1.
 */
class Solution {
    public int maxProduct(int[] nums) {
        // Track the min and max contiguous product ending at the current index.
        // Initialize with nums[0] so single-element and all-negative arrays work.
        int currMin = nums[0];
        int currMax = nums[0];

        // Track the global maximum product found across all subarrays so far.
        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Save the old currMax before overwriting it, because currMin needs
            // the previous step's currMax to compute its candidates accurately.
            int temp = currMax;

            // New max ending at i is the best of:
            //   - Starting fresh: nums[i]
            //   - Extending prev max (best when nums[i] is positive)
            //   - Extending prev min (best when nums[i] is negative and flips the sign)
            currMax = Math.max(nums[i], Math.max(nums[i] * currMax, nums[i] * currMin));

            // New min ending at i uses the same three candidates (with saved `temp`),
            // keeping the most negative value in case another negative appears later.
            currMin = Math.min(nums[i], Math.min(nums[i] * temp, nums[i] * currMin));

            // Update the global answer if the best subarray ending at i beats it.
            ans = Math.max(ans, currMax);
        }

        return ans;
    }
}
