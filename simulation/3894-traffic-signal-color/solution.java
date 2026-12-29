// 3894. Traffic Signal Color
// https://leetcode.com/problems/traffic-signal-color/
// Easy | Java | Accepted 2026-12-28
// Runtime 1 ms | Memory 42.6 MB

class Solution {
    public String trafficSignal(int timer) {
        if(timer==0)
        {
            return "Green";
        }
        if(timer==30)
        {
            return "Orange";
        }
        if(timer>30 && timer<=90)
        {
            return "Red";
        }
        return "Invalid";
    }
}
