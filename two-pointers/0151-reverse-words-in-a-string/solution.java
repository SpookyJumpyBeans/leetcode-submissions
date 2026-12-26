// 151. Reverse Words in a String
// https://leetcode.com/problems/reverse-words-in-a-string/
// Medium | Java | Accepted 2026-12-25
// Runtime 7 ms | Memory 43.7 MB

class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        String[] temp = s.split("\\s+");
        StringBuilder ans = new StringBuilder();
        for(int i = temp.length-1; i>=0; i--)
        {
            ans.append(temp[i]).append(" ");
        }
        return ans.toString().trim();
    }
}
