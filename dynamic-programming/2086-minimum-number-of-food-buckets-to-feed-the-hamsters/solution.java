// 2086. Minimum Number of Food Buckets to Feed the Hamsters
// https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
// Medium | Java | Accepted 2026-12-07
// Runtime 6 ms | Memory 46.5 MB

class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.indexOf("HHH")>=0 || (hamsters.length()==1 && hamsters.charAt(0)=='H') || (hamsters.charAt(0)=='H' && hamsters.charAt(1)=='H') || (hamsters.charAt(hamsters.length()-1)=='H' && hamsters.charAt(hamsters.length()-2)=='H'))
        {
            return -1;
        }
        int count = 0;
        char[] temp = hamsters.toCharArray();
        for(int i = 0; i<=hamsters.length()-3; i++)
        {
            if(temp[i]=='H' && temp[i+1]=='.' && temp[i+2]=='H')
            {
                temp[i] = '.';
                temp[i+2] = '.';
                i+=2;
                count++;
            }
        }
        for(char c : temp)
        {
            if(c=='H')
            {
                count++;
            }
        }
        return count;
    }
}
