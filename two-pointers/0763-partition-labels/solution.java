// 763. Partition Labels
// https://leetcode.com/problems/partition-labels/
// Medium | Java | Accepted 2026-12-07
// Runtime 5 ms | Memory 42.5 MB

class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] furthestIndex = new int[26];
        for(int i = 0; i<s.length(); i++)
        {
            furthestIndex[s.charAt(i)-'a'] = i;
        }
        //Keep track of the last appearance of every letter in the string
        //We basically keep increasing the window if we hit a character with a last appearing index greater than our current max index until we reach the index of the last appearance of a string
        List<Integer> ans = new ArrayList<>();
        int max = 0;
        int start = 0;
        for(int i = 0; i<s.length(); i++)
        {
            max = Math.max(max, furthestIndex[s.charAt(i)-'a']); //Calculate if the current character's last occurrence extends the window
            if(i==max) //If we reach the index of a character with the furthest last appearance, then we have completed a part
            {
                ans.add(i-start+1); //Add the size of the part
                start = i+1; //Start a new part
            }
        }
        return ans;
    }
}
