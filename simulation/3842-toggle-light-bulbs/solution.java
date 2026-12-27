// 3842. Toggle Light Bulbs
// https://leetcode.com/problems/toggle-light-bulbs/
// Easy | Java | Accepted 2026-12-26
// Runtime 3 ms | Memory 46.4 MB

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] b = new boolean[101];
        for(int i : bulbs)
        {
            b[i] = !b[i];
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i<=100; i++)
        {
            if(b[i])
            {
                ans.add(i);
            }
        }
        return ans;
    }
}
