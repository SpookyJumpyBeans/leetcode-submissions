// 3806. Maximum Bitwise AND After Increment Operations
// https://leetcode.com/problems/maximum-bitwise-and-after-increment-operations/
// Hard | Java | Accepted 2026-12-20
// Runtime 439 ms | Memory 52 MB

class Solution {
    public int maximumAND(int[] nums, int k, int m) {
        // IDEA: build the answer greedily from the highest bit down.
        // A higher bit is worth more than all lower bits combined, so if we can
        // afford to add a bit, we always take it. Keep checking lower bits on top.
        int candidate = 0;  // bits locked in so far

        for(int i = 30; i>=0; i--)
        {
            // temp = the answer we're TESTING: locked-in bits + this new bit
            int temp = candidate | (1<<i);

            // min-heap of "cost to make nums[j] contain every bit of temp"
            // (AND of m numbers has a bit only if ALL of them have it,
            //  so each chosen number must be a supermask of temp)
            PriorityQueue<Integer> pq = new PriorityQueue<>((a, b)->Integer.compare(a, b));

            for(int j = 0; j<nums.length; j++)
            {
                // We can only ADD, so find the smallest target >= nums[j]
                // with (target & temp) == temp. Cost = target - nums[j].

                if(nums[j]>=temp)
                {   
                    if((temp&nums[j])==temp)
                    {
                        // CASE 1: already contains all of temp's bits -> free
                        // e.g. nums[j]=7 (0111), temp=6 (0110) -> cost 0
                        pq.add(0);
                    }
                    else
                    {
                        // CASE 3: bigger than temp but missing some bits.
                        // Find the HIGHEST bit p that temp needs but nums[j] lacks.
                        //   - above p: keep nums[j]'s bits (they already cover temp there)
                        //   - at p:    turn the bit on (this pushes the number up)
                        //   - below p: everything can reset, so keep only temp's bits
                        // e.g. nums[j]=9 (1001), temp=6 (0110):
                        //   p=2 -> 1100 | 0010 = 1110 (14), cost 5
                        int missing = temp & ~nums[j];                      // bits temp needs that nums[j] lacks
                        int p = 31 - Integer.numberOfLeadingZeros(missing); // index of highest such bit
                        int diff = (((nums[j]>>p)|1) << p)                  // keep high bits, set bit p, zero below
                                 | (temp & ((1 << p)-1));                    // add back temp's bits below p
                        pq.add(diff-nums[j]);                               // diff is the TARGET; cost = target - original
                    }
                }
                else if(temp-nums[j]<=k)
                {
                    // CASE 2: smaller than temp -> cheapest target is temp itself
                    // e.g. nums[j]=3 (0011), temp=6 (0110) -> cost 3
                    // (skip if this one number alone already costs more than k)
                    pq.add(temp-nums[j]);
                }
            }

            // Pick the m cheapest numbers and see if the total fits in budget k
            if(pq.size()>=m)
            {
                long costs = 0;  // long: summing m costs near 1e9 overflows int
                for(int l = 0; l<m; l++)
                {
                    costs+=pq.poll();
                }
                if(costs<=k)
                {
                    // Affordable -> lock this bit in, then keep trying lower bits
                    // (don't return early: lower bits can still be added on top)
                    candidate = temp;
                }
            }
            // If not affordable: skip this bit, candidate stays the same
        }
        return candidate;
    }
}
