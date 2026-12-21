// 1961. Check If String Is a Prefix of Array
// https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// Easy | Java | Accepted 2026-12-20
// Runtime 1 ms | Memory 44.1 MB

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder temp = new StringBuilder();
        for(String ss : words)
        {
            temp.append(ss);
            if(temp.toString().equals(s))
            {
                return true;
            }
        }
        return false;
    }
}
