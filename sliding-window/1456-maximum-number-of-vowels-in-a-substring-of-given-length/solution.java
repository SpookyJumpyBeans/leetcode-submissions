// 1456. Maximum Number of Vowels in a Substring of Given Length
// https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/
// Medium | Java | Accepted 2026-12-25
// Runtime 20 ms | Memory 45.8 MB

class Solution {
    public int maxVowels(String s, int k) {
        int p1 = 0;
        int p2 = 0;
        int max = 0;
        int currCount = 0;
        String vowels = "aeiou";
        max = Math.max(currCount, max);
        while(p2<s.length())
        {
            if(p2<k)
            {
                if(vowels.indexOf(s.charAt(p2))>=0)
                {
                    currCount++;
                }
                p2++;
            }
            else
            {
                if(vowels.indexOf(s.charAt(p2))>=0)
                {
                    currCount++;
                }
                if(vowels.indexOf(s.charAt(p1))>=0)
                {
                    currCount--;
                }
                p1++;
                p2++;
            }
            max = Math.max(currCount, max);
        }
        return max;
    }
}
