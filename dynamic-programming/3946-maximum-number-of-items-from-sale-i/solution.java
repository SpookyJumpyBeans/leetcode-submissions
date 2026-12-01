// 3946. Maximum Number of Items From Sale I
// https://leetcode.com/problems/maximum-number-of-items-from-sale-i/
// Medium | Java | Accepted 2026-11-29
// Runtime 1584 ms | Memory 274.3 MB

class Solution {
    Map<Integer, Integer> freeItems = new HashMap<>();
    int[][][] dp;
    public int maximumSaleItems(int[][] items, int budget) {
        //3D Memoization solution
        //Need to keep track of the index of the item we're currently at
        //Need to keep track of the budget we're currently at
        //Need to keep track of whether we've bought this item already or not
        dp = new int[items.length][budget+1][2];
        for(int i = 0; i<items.length; i++)
        {
            for(int j = 0; j<items.length; j++)
            {
                if(j!=i && items[j][0]%items[i][0]==0)
                {
                    freeItems.put(i, freeItems.getOrDefault(i, 0)+1); //This calculates the additional free items we get if we purchase the item at index i
                }
            }
        }
        for(int[][] d : dp)
        {
            for(int[] dd : d)
            {
                Arrays.fill(dd, -1);
            }
        }
        return recurse(items, budget, 0, 0); //Call the recursion function at index 0 with bought being 0 and leftOver being budget
    }

    public int recurse(int[][] items, int leftOver, int ind, int bought)
    {
        if(ind>=items.length) //If we've reached the end of the items array, return 0 (no more items to buy)
        {
            return 0;
        }
        if(dp[ind][leftOver][bought]!=-1) //Check cache
        {
            return dp[ind][leftOver][bought];
        }
        int free = 0;
        int stay = 0;
        if(bought==0 && freeItems.get(ind)!=null) //If we haven't already bought the item at i already (bought = 0), then we get from the map how many free gifts we get. Else, free is 0
        {   
            free = freeItems.get(ind);
        }
        if(leftOver>=items[ind][1]) //If we have enough money to buy the item at index ind
        {
            stay = free + 1 + recurse(items, leftOver-items[ind][1], ind, 1); //Add free and 1 (the purchase of the item at ind) and the result of the recursion of staying at this index (budget decreases by items[ind][1] and bought now stays at 1 so we don't get any more freebies)
        }
        int skip = recurse(items, leftOver, ind+1, 0); //Or we can skip this current item
        return dp[ind][leftOver][bought] = Math.max(stay, skip); //Store the max of the two decisions in the 3D DP Cache
    }
}
