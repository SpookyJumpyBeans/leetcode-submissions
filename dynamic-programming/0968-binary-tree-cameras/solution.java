// 968. Binary Tree Cameras
// https://leetcode.com/problems/binary-tree-cameras/
// Hard | Java | Accepted 2026-12-21
// Runtime 0 ms | Memory 44.1 MB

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
    int count = 0;
    public int minCameraCover(TreeNode root) {
        if(dfs(root)==0) //If the root is the only node in the tree, dfs(root) will return 0, which means the root needs its own camera
        {
            return ++count;
        }
        return count;
    }

    public int dfs(TreeNode root)
    {
        //0 means the node need covering
        //1 means the node is covered
        //2 means the node is a camera
        if(root==null)
        {
            return 1; //If we go out of bounds, treat the out of bounds as already covered
        }
        int left = dfs(root.left); //Check the left child
        int right = dfs(root.right); //Check the right child
        if(left==1 && right==1) //If both the left and right children are covered, then that means the parent is out of the range of coverage and needs covering
        {
            return 0;
        }
        if(left==0 || right == 0) //If either child needs covering, the current node must be a camera
        {
            count++;
            return 2;
        }
        return 1; //The other case is where the children are cameras and the current node is covered
    }
}
