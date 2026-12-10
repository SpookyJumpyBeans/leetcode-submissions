// 2301. Match Substring After Replacement
// https://leetcode.com/problems/match-substring-after-replacement/
// Hard | Java | Accepted 2026-12-09
// Runtime 114 ms | Memory 46.2 MB

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        if(sub.length()>s.length())
        {
            return false;
        }
        boolean[][] can = new boolean[128][128]; //Use a 2D Boolean array (adjacency matrix) where the row is the old and the column is the new to check whether we can go from one character to another
        for(char[] c : mappings)
        {
            can[c[0]][c[1]] = true; //Map out all the possible mappings
        }
        for(int i = 0; i<=s.length()-sub.length(); i++) //Start with windows of size sub and move through s and find all possible windows
        {
            boolean flag1 = false;
            for(int j = 0; j<sub.length(); j++) //Go through sub's characters and see if you can map every single character in sub to a character in the window of s
            {
                char subC = sub.charAt(j);
                char targC = s.charAt(i+j);
                if(subC==targC)
                {
                    continue;
                }
                if(!can[subC][targC]) //Check if you can change the character from sub's to s's desired character
                {
                    flag1 = true;
                    break;
                }
            }
            if(!flag1) //If you can, return true
            {
                return true;
            }
        }
        return false; //Return false if no matches were found
    }
}
