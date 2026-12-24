// 3545. Minimum Deletions for At Most K Distinct Characters
// https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
// Easy | Java | Accepted 2026-12-23
// Runtime 4 ms | Memory 43.7 MB

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char c : s.toCharArray())
        {
            freq[c-'a']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(a, b));
        for(int i : freq)
        {
            if(i>0)
            {
                pq.add(i);
            }
        }
        int count = 0;
        while(pq.size()>k)
        {
            count+=pq.poll();
        }
        return count;
    }
}
