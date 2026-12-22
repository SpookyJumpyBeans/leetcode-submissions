// 508. Most Frequent Subtree Sum
// https://leetcode.com/problems/most-frequent-subtree-sum/
// Medium | Java | Accepted 2026-12-21
// Runtime 3 ms | Memory 47.3 MB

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
    Map<Integer, Integer> map = new HashMap<>();
    int max = 0;
    public int[] findFrequentTreeSum(TreeNode root) {
        //Use a hashmap to keep track of the frequencies of sums
        //Also keep track of the max frequency for a sum observed
        recurse(root);
        List<Integer> ans = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : map.entrySet())
        {
            if(entry.getValue()==max) //Any entry in the map that has the same frequency as the max frequency observed gets added to the list
            {
                ans.add(entry.getKey());
            }
        }
        int[] anss = new int[ans.size()]; //Convert the list to an array and return
        for(int i = 0; i<ans.size(); i++)
        {
            anss[i] = ans.get(i);
        }
        return anss;
    }

    public int recurse(TreeNode root)
    {
        if(root==null)
        {
            return 0;
        }
        int left = recurse(root.left); //Get the sum of left subtree and right subtree and add it to the root
        int right = recurse(root.right);
        int sum = left + right + root.val;
        map.put(sum, map.getOrDefault(sum, 0)+1); //Update the frequency of this sum 
        max = Math.max(max, map.get(sum)); //Update the max frequency observed
        return sum;
    }
}
