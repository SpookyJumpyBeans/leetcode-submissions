// 121. Best Time to Buy and Sell Stock
// https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
// Easy | Java | Accepted 2026-12-28
// Runtime 1 ms | Memory 93.8 MB

class Solution {
    public int maxProfit(int[] prices) {
        int maxP = 0;
        int min = Integer.MAX_VALUE;
        for(int i : prices)
        {
            min = Math.min(i, min);
            maxP = Math.max(i-min, maxP);
        }
        return maxP;
    }
}
