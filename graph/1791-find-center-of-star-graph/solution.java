// 1791. Find Center of Star Graph
// https://leetcode.com/problems/find-center-of-star-graph/
// Easy | Java | Accepted 2026-12-31
// Runtime 0 ms | Memory 110.4 MB

class Solution {
    public int findCenter(int[][] edges) {
        Set<Integer> star = new HashSet<>();
        for(int[] e : edges)
        {
            if(!star.add(e[0]))
            {
                return e[0];
            }
            if(!star.add(e[1]))
            {
                return e[1];
            }
        }
        return -1;
    }
}
