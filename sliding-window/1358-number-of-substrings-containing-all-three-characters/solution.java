// 1358. Number of Substrings Containing All Three Characters
// https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/
// Medium | Java | Accepted 2026-12-08
// Runtime 17 ms | Memory 45.3 MB

class Solution {
    public int numberOfSubstrings(String s) {
        int[] count = new int[3];
        boolean a = false;
        boolean b = false;
        boolean c = false;
        for(char ch : s.toCharArray())
        {
           if(ch=='a')
           {
            a = true;
           }
           if(ch=='b')
           {
            b = true;
           }
           if(ch=='c')
           {
            c = true;
           }
        }
        if(!(a&&b&&c)) //First check if a, b, and c appear at least once
        {
            return 0;
        }
        int counts = 0;
        int j = 0; //j is the left boundary of the window 
        //We shrink the window by incrementing j
        for(int i = 0; i<s.length(); i++) //i is the right boundary of the window
        //We expand the window by incrementing i
        {
          count[s.charAt(i)-'a']++; //Increment i
          while(count[0]>0 && count[1]>0 && count[2]>0) 
          //While we have a valid window that has all 3 characters at least once
          {
            counts+=s.length()-i; //Add the current window plus all windows that extend to the end of the string (if this window is valid, every string extended to the end of the string will be valid)
            count[s.charAt(j)-'a']--; //Now shink the window to see if it's still valid
            j++;
            //This finds all the valid minimum windows that end at i
          }
        }
        return counts;
    }
}
