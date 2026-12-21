// 3983. Subsequence After One Replacement
// https://leetcode.com/problems/subsequence-after-one-replacement/
// Medium | Java | Accepted 2026-12-11
// Runtime 21 ms | Memory 47.6 MB

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length() > t.length())
        {
            return false;
        }
        int[] pref = new int[s.length()];
        int[] suff = new int[s.length()];
        int i = 0; 
        int j = 0;
        Arrays.fill(pref, t.length());
        Arrays.fill(suff, -1);
        while(i<s.length() && j<t.length())
        {
            if(s.charAt(i)==t.charAt(j))
            {
                pref[i] = j;
                i++;
            }
            j++;
        }
        i = s.length()-1; 
        j = t.length()-1;
        while(i>=0 && j>=0)
        {
            if(s.charAt(i)==t.charAt(j))
            {
                suff[i] = j;
                i--;
            }
            j--;
        }
        for(int k = 0; k<s.length(); k++)
        {
            int L = (k==0) ? -1 : pref[k-1];
            int R = (k==s.length()-1) ? t.length() : suff[k+1];
            if(L<R-1)
            {
                return true;
            }
        }
        return false;
    }
}
