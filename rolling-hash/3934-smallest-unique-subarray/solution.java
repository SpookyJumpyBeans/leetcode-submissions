// 3934. Smallest Unique Subarray
// https://leetcode.com/problems/smallest-unique-subarray/
// Hard | Java | Accepted 2026-11-26
// Runtime 517 ms | Memory 203.5 MB

class Solution {
    public int smallestUniqueSubarray(int[] nums) {
        int l = 1;
        int r = nums.length;
        int minLength = 0;

        while(l<=r)
        {
            int length = l + (r-l)/2;
            if(getSubarrays(length, nums))
            {
                minLength = length;
                r = length-1;
            }
            else
            {
                l = length+1;
            }
        }
        return minLength;
    }
    
boolean getSubarrays(int length, int[] nums) {
    final long B1 = 1_000_003L, M1 = 1_000_000_007L;
    final long B2 = 1_000_033L, M2 = 1_000_000_009L;

    long pow1 = 1, pow2 = 1;
    for (int i = 0; i < length - 1; i++) {
        pow1 = (pow1 * B1) % M1;
        pow2 = (pow2 * B2) % M2;
    }

    Map<Long, Integer> map = new HashMap<>();
    long h1 = 0, h2 = 0;

    for (int i = 0; i < nums.length; i++) {
        long in = nums[i] + 1L;
        h1 = (h1 * B1 + in) % M1;
        h2 = (h2 * B2 + in) % M2;

        if (i >= length - 1) {
            long key = (h1 << 32) | h2;
            map.put(key, map.getOrDefault(key, 0) + 1);

            long out = nums[i - length + 1] + 1L;
            h1 = (h1 - (out * pow1) % M1 + M1) % M1;
            h2 = (h2 - (out * pow2) % M2 + M2) % M2;
        }
    }

    for (int freq : map.values()) {
        if (freq == 1) return true;
    }
    return false;
}
}
