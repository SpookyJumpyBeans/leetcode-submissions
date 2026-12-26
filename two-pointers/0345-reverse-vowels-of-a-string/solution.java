// 345. Reverse Vowels of a String
// https://leetcode.com/problems/reverse-vowels-of-a-string/
// Easy | Java | Accepted 2026-12-25
// Runtime 4 ms | Memory 45.7 MB

class Solution {
    public String reverseVowels(String s) {
        char[] temp = s.toCharArray();
        int p1 = 0;
        int p2 = s.length()-1;
        String vowels = "aeiouAEIOU";
        while(p1<=p2)
        {
           while(vowels.indexOf(temp[p1])<0 && p1<p2)
           {
            p1++;
           }
           while(vowels.indexOf(temp[p2])<0 && p1<p2)
           {
            p2--;
           }
           char tempp = temp[p1];
           temp[p1] = temp[p2];
           temp[p2] = tempp;
           p1++;
           p2--;
        }
        return new String(temp);
    }
}
