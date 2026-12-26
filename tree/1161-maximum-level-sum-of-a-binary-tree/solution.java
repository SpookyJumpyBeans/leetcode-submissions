// 1161. Maximum Level Sum of a Binary Tree
// https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/
// Medium | Java | Accepted 2026-12-25
// Runtime 8 ms | Memory 48.6 MB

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
class Solution {
    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode> bfs = new ArrayDeque<>();
        bfs.add(root);
        int max = Integer.MIN_VALUE;
        int maxLevel = 0;
        int level = 1;
        while(!bfs.isEmpty())
        {
            int nodes = bfs.size();
            int currSum = 0;
            for(int i = 0; i<nodes; i++) //For Tree BFS, use a for loop to go level by level (when tracking depth matters)
            {
                TreeNode currNode = bfs.poll();
                currSum+=currNode.val;
                if(currNode.left!=null)
                {
                    bfs.add(currNode.left);
                }
                if(currNode.right!=null)
                {
                    bfs.add(currNode.right);
                }
            }
            if(currSum>max)
            {
                max = currSum;
                maxLevel = level;
            }
            level++;
        }
        return maxLevel;
    }
}
