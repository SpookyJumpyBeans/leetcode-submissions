// 1518. Water Bottles
// https://leetcode.com/problems/water-bottles/
// Easy | Java | Accepted 2026-12-22
// Runtime 0 ms | Memory 41.9 MB

class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int count = 0;
        int emptyBottles = 0;
        while(numBottles>0)
        {
            int temp = emptyBottles;
            count+=numBottles;
            emptyBottles = (numBottles+emptyBottles)%numExchange;
            numBottles = (numBottles+temp)/numExchange;
        }
        return count;
    }
}
