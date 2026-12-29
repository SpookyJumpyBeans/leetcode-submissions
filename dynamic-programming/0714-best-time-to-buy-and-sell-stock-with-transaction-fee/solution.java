// 714. Best Time to Buy and Sell Stock with Transaction Fee
// https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/
// Medium | Java | Accepted 2026-12-28
// Runtime 41 ms | Memory 77.4 MB

class Solution {
    int[][] dp;
    public int maxProfit(int[] prices, int fee) {
        //Just like best time to buy and sell stock with cooldown but just increment by 1 and also subtract the fee every buy
        //2D DP
        //Store the maxProfix starting at index i and whether we're currently holding a stock or not
        dp = new int[prices.length][2];
        for(int[] d : dp)
        {
            Arrays.fill(d, -1);
        }
        return recurse(prices, 0, fee, 0); //At the start, we are not holding a stock (hold = 0)
    }

    public int recurse(int[] prices, int ind, int fee, int hold)
    {
        if(ind>=prices.length)
        {
            return 0;
        }
        if(dp[ind][hold]!=-1)
        {
            return dp[ind][hold];
        }
        int max = 0;
        if(hold==0) //If we aren't holding a stock, we have 2 options
        {
            max = Math.max(max, recurse(prices, ind+1, fee, 1)-fee-prices[ind]); //Buy now
            //Stubtract both the cost of the fee and the cost of buying the stock (We only subtract fee once so subtract it when we buy a stock)
            max = Math.max(max, recurse(prices, ind+1, fee, 0)); //Don't buy and keep waiting
        }
        if(hold==1)
        {
            max = Math.max(max, recurse(prices, ind+1, fee, 0)+prices[ind]); //Sell now 
            //When we sell a stock, we add the price of the stock to the result of the recursion for the next index
            max = Math.max(max, recurse(prices, ind+1, fee, 1));//Hold the stock
        }
        return dp[ind][hold] = max;
    }
}
