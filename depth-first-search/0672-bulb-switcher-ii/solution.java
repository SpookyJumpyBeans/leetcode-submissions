// 672. Bulb Switcher II
// https://leetcode.com/problems/bulb-switcher-ii/
// Medium | Java | Accepted 2026-12-25
// Runtime 0 ms | Memory 41.4 MB

class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) return 1;
        if (n == 1) return 2;
        if (n == 2 && presses == 1) return 3;
        if (n == 2 || presses == 1) return 4;
        if (presses == 2) return 7;
        if (presses > 2) return 8;
        return -1;
    }
}
