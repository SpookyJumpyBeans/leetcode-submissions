// 2262. Total Appeal of A String
// https://leetcode.com/problems/total-appeal-of-a-string/
// Hard | Java | Accepted 2026-12-23
// Runtime 6 ms | Memory 46.3 MB

import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        long totalSum = 0;
        long currentAppeal = 0;
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1); // -1 means the character hasn't appeared yet

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            // Add the number of substrings ending at i where s[i] is newly distinct
            currentAppeal += (i - lastPos[c]);
            totalSum += currentAppeal;
            lastPos[c] = i;
        }

        return totalSum;
    }
}
