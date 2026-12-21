// 2295. Replace Elements in an Array
// https://leetcode.com/problems/replace-elements-in-an-array/
// Medium | Java | Accepted 2026-12-11
// Runtime 58 ms | Memory 145.2 MB

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<nums.length; i++)
        {
            map.put(nums[i], i);
        }
        for(int[] op : operations)
        {
            int ind = map.get(op[0]);
            nums[map.get(op[0])] = op[1];
            map.remove(op[0]);
            map.put(op[1], ind);
        }
        return nums;
    }
}
