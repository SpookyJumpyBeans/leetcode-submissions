// 437. Path Sum III
// https://leetcode.com/problems/path-sum-iii/
// Medium | Java | Accepted 2026-12-25
// Runtime 4 ms | Memory 45.7 MB

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

/**
 * Problem: 437. Path Sum III (Downward paths only)
 *
 * Intuition:
 *   Treat every root-to-node path like a 1D array of numbers.
 *   We want to count contiguous subarrays (vertical downward slices) that sum to targetSum.
 *
 * Core Invariant:
 *   If currSum is the prefix sum from the root to the current node, then any ancestor
 *   along the current path with prefix sum (currSum - targetSum) marks the start of
 *   a valid downward path ending at the current node:
 *       currSum - ancestorPrefixSum == targetSum
 *
 * Key Edge Cases:
 *   1. Overflow: Node values can be up to +/- 10^9 and tree depth up to 1000,
 *      so currSum and map keys must be `long` instead of `int`.
 *   2. Root-starting paths: Seed the map with {0L -> 1} so that when currSum == targetSum,
 *      looking up (currSum - targetSum == 0) counts the path starting at the root.
 *   3. No cross-branch leaking: Paths cannot go up from left subtree into right subtree,
 *      so we must backtrack (decrement/remove currSum from map and subtract root.val)
 *      before returning to the parent.
 *
 * Complexity:
 *   Time:  O(n) - each node is visited once with O(1) average HashMap operations.
 *   Space: O(h) - recursion stack + prefix sum map bounded by tree height h
 *                 (O(log n) balanced, O(n) skewed).
 */
class Solution {
    int count = 0;
    // Maps: prefixSum -> frequency of that prefixSum along the CURRENT root-to-node path
    Map<Long, Integer> map = new HashMap<>();
    long currSum = 0;

    public int pathSum(TreeNode root, int targetSum) {
        // Base case: an empty prefix before the root has sum 0 (seen once).
        // Ensures paths starting directly at the root are counted.
        map.put(0L, 1);
        recurse(root, targetSum);
        return count;
    }

    public void recurse(TreeNode root, int targetSum) {
        if (root == null) {
            return;
        }

        // 1. Extend the current path's running prefix sum
        currSum += root.val;

        // 2. Check how many earlier prefixes on this path form a valid subpath ending here
        //    (Checked BEFORE adding currSum to the map so targetSum == 0 doesn't count
        //     an empty subpath of the current node minus itself.)
        if (map.containsKey(currSum - targetSum)) {
            count += map.get(currSum - targetSum);
        }

        // 3. Record the current prefix sum so descendants can use it
        map.put(currSum, map.getOrDefault(currSum, 0) + 1);

        // 4. Explore both downward branches
        recurse(root.left, targetSum);
        recurse(root.right, targetSum);

        // 5. Backtrack: undo this node's contribution before returning to parent
        //    so sibling subtrees don't see prefix sums from this branch
        if (map.get(currSum) == 1) {
            map.remove(currSum);
        } else {
            map.put(currSum, map.get(currSum) - 1);
        }
        currSum -= root.val;
    }
}
