// 3530. Maximum Profit from Valid Topological Order in DAG
// https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/
// Hard | Java | Accepted 2026-12-29
// Runtime 618 ms | Memory 153.5 MB

class Solution {
    // dp[mask] caches the max additional profit achievable from the remaining
    // nodes given the exact subset of already-processed nodes in `mask`.
    int[] dp;

    public int maxProfit(int n, int[][] edges, int[] score) {
        // Since we have to try every valid ordering, we use bitmask DP.
        // `mask` tracks which nodes have already been processed (bit i = 1 -> done).
        // We don't need a 2D array because `order` is uniquely determined by bitCount(mask) + 1.
        dp = new int[1 << n];
        Arrays.fill(dp, -1); // -1 marks unvisited states

        // prereq[v] is a bitmask of all nodes u that must be processed BEFORE node v.
        // This compresses the reverse graph into a single int per node for O(1) checks.
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]); // edge e[0] -> e[1]: set bit e[0] in prereq[e[1]]
        }

        // Start with no nodes processed (mask = 0) and 1-based position multiplier (order = 1).
        return dfs(0, 1, score, n, prereq);
    }

    public int dfs(int mask, int order, int[] score, int n, int[] prereq) {
        // Base case: all n nodes have been placed (no more profit to add).
        if (order > n) {
            return 0;
        }
        // Return cached result if this subset of processed nodes was already solved.
        if (dp[mask] != -1) {
            return dp[mask];
        }

        int max = 0;
        for (int i = 0; i < n; i++) {
            int pre = prereq[i];
            // Node i can be placed next if:
            // 1. (mask & (1 << i)) == 0  -> node i has NOT been processed yet
            // 2. (pre & mask) == pre      -> ALL prerequisites of i are already in `mask`
            if ((mask & (1 << i)) == 0 && (pre & mask) == pre) {
                // Take node i at position `order`, turn its bit on with (mask | (1 << i)),
                // and recurse for the remaining nodes at `order + 1`.
                // No backtracking needed since `mask` and `order` are passed by value.
                max = Math.max(max, order * score[i] + dfs(mask | (1 << i), order + 1, score, n, prereq));
            }
        }

        // Memoize and return the best profit from this state.
        return dp[mask] = max;
    }
}
