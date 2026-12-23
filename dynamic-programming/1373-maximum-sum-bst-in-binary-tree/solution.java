// 1373. Maximum Sum BST in Binary Tree
// https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/
// Hard | Java | Accepted 2026-12-23
// Runtime 8 ms | Memory 62.8 MB

class Solution {
    // Tracks the maximum sum found across all valid BST subtrees.
    // Initialized to 0 so that if all valid BSTs have negative sums, we return 0 (empty BST).
    int max = 0;

    public int maxSumBST(TreeNode root) {
        recurse(root);
        return max;
    }

    /**
     * Post-order DFS returning a 4-element state array for the subtree rooted at `root`:
     *   [0] isBST       : 1 if this subtree is a valid BST, 0 otherwise
     *   [1] sum         : sum of all node values in this subtree
     *   [2] largestVal  : maximum value in this subtree
     *   [3] smallestVal : minimum value in this subtree
     *
     * Note: Both min and max are returned because a node doesn't know whether
     * it is its parent's left child (parent needs max) or right child (parent needs min).
     */
    public int[] recurse(TreeNode root) {
        // Base case: an empty subtree is a valid BST with sum 0.
        // Setting largestVal = MIN_VALUE and smallestVal = MAX_VALUE ensures that
        // any leaf node automatically satisfies:
        //   left.largestVal < node.val < right.smallestVal
        // and Math.max / Math.min naturally collapse to node.val.
        if (root == null) {
            return new int[]{1, 0, Integer.MIN_VALUE, Integer.MAX_VALUE};
        }

        // Post-order traversal: evaluate left and right subtrees first
        int[] left = recurse(root.left);
        int[] right = recurse(root.right);

        // Current subtree is NOT a valid BST if:
        //  - Either child subtree is already invalid (left[0] == 0 || right[0] == 0)
        //  - Current node is not strictly greater than the left subtree's max (root.val <= left[2])
        //  - Current node is not strictly less than the right subtree's min (root.val >= right[3])
        if (left[0] == 0 || right[0] == 0 || root.val <= left[2] || root.val >= right[3]) {
            // Only index [0] = 0 matters here; ancestors will short-circuit immediately
            return new int[]{0, 0, 0, 0};
        }

        // Current subtree IS a valid BST: compute its sum and updated value bounds
        int sum = root.val + left[1] + right[1];
        int largestVal = Math.max(root.val, Math.max(left[2], right[2]));
        int smallestVal = Math.min(root.val, Math.min(left[3], right[3]));

        // Update the global maximum BST sum
        max = Math.max(sum, max);

        return new int[]{1, sum, largestVal, smallestVal};
    }
}
