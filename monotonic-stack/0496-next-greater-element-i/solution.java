// 496. Next Greater Element I
// https://leetcode.com/problems/next-greater-element-i/
// Easy | Java | Accepted 2026-12-21
// Runtime 4 ms | Memory 44.8 MB

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> stack = new Stack<>();
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums2)
        {
            while(!stack.isEmpty() && stack.peek()<num)
            {
                int smaller = stack.pop();
                map.put(smaller, num);
            }
            stack.push(num);
        }
        while(!stack.isEmpty())
        {
            map.put(stack.pop(), -1);
        }
        int[] ans = new int[nums1.length];
        for(int i = 0; i<nums1.length; i++)
        {
            ans[i] = map.get(nums1[i]);
        }
        return ans;
    }
}
