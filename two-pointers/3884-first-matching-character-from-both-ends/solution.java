// 3884. First Matching Character From Both Ends
// https://leetcode.com/problems/first-matching-character-from-both-ends/
// Easy | Java | Accepted 2026-12-08
// Runtime 1 ms | Memory 42.8 MB

class Solution {
    public int firstMatchingIndex(String s) {
        int p1 = 0;
        int p2 = s.length()-1;
        while(p1<=p2)
        {
            if(s.charAt(p1)==s.charAt(p2))
            {
                return p1;
            }
            p1++;
            p2--;
        }
        return -1;
    }
}
