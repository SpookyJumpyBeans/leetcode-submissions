// 3360. Stone Removal Game
// https://leetcode.com/problems/stone-removal-game/
// Easy | Java | Accepted 2026-11-26
// Runtime 0 ms | Memory 41.7 MB

class Solution {
    public boolean canAliceWin(int n) {
        if(n<10)
        {
            return false;
        }
        n-=10;
        int start = 9;
        boolean turn = false;
        while(start<=n)
        {
            n-=start;
            turn = !turn;
            start--;
            if(start>n)
            {
                return !turn;
            }
        }
        return !turn;
    }
}
