// 998. Maximum Binary Tree II
// https://leetcode.com/problems/maximum-binary-tree-ii/
// Medium | Java | Accepted 2026-12-22
// Runtime 0 ms | Memory 43 MB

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
    List<Integer> og = new ArrayList<>();
    public TreeNode insertIntoMaxTree(TreeNode root, int val) {
       if(val>root.val) //If val is greater than the root node, make the root node val's left child
       {
        TreeNode temp = new TreeNode(val);
        temp.left = root;
        return temp;
       }
       //Key observation:
       //The list for a can be rebuilt using a inorder traversal of the TreeNode root
       recurse(root);
       og.add(val); //Append the new value to the list
       return build(0, og.size()); //Rebuild the entire list with the new value
    }

    public TreeNode build(int start, int end)
    {
        if(start==end) //If the list is empty, return null
        {
            return null;
        }
        int max = 0; //Find the maximum value in the list from start to end
        int ind = 0; //Find what index this maximum value occurs at
        for(int i = start; i<end; i++)
        {
            if(og.get(i)>max)
            {
                max = og.get(i);
                ind = i;
            }
        }
        TreeNode root = new TreeNode(max); //Make a root node with the maximum value
        root.left = build(start, ind); //Build the left subtree by calling build on the left side of the index the max value is at
        root.right = build(ind+1, end); //Build the right subtree by calling build on the right side of the index the max value is at
        return root; //Return the root
    }

    public void recurse(TreeNode root) //Inorder traversal of the original tree
    //Add every integer value to the list
    {
        if(root==null)
        {
            return;
        }
        recurse(root.left);
        og.add(root.val);
        recurse(root.right);
    }
}
