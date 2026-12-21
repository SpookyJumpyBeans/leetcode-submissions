// 1844. Replace All Digits with Characters
// https://leetcode.com/problems/replace-all-digits-with-characters/
// Easy | Java | Accepted 2026-12-13
// Runtime 0 ms | Memory 42.6 MB

class Solution {
    public String replaceDigits(String s) {
        char[] str = s.toCharArray();
        for(int i = 0; i<str.length; i+=2)
        {
            if(i==str.length-1)
            {
                break;
            }
            int shift = str[i+1] - '0';
            str[i+1] = (char)(str[i]+shift);
        }
        return new String(str);
    }
}
