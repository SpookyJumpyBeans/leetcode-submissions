// 3413. Maximum Coins From K Consecutive Bags
// https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/
// Medium | Java | Accepted 2026-12-16
// Runtime 86 ms | Memory 185.9 MB

class Solution {
    public long maximumCoins(int[][] coins, int k) {
        Arrays.sort(coins, (a, b) -> Integer.compare(a[0], b[0])); //First sort the 2D array by starting values
        //An optimal strating point for the k window is either at the start or end-k of an interval of coins
        //Go from start to start + k or go from end-k to end for the window of k for each interval containing coins
        //Get the max coins gathered from all intervals testing both an interval of k at start and an interval at end-k
        long maxCoins = 0; 
        long currCoins = 0; //Use sliding window to optimize and give an O(N) solution
        //currCoins keeps track of all the coins in all the full windows we've covered
        //Partial coverage of a window is dealt with inside each iteration
        int j = 0; //j represents the furthest full window we've covered
        for(int i = 0; i<coins.length; i++)
        {
            if(j<i) //If j falls behind i, it means that the k window hasn't covered a full interval, so we can just try the current interval i 
            {
                j = i;
            }
            if(j>=coins.length) //If our window k goes past the end of the last interval in coins, then we've already found our answer
            {
                break;
            }
            int[] curr = coins[j]; //Get the current interval of coins that we've been able to reach
            long intervalEnd = (long)coins[i][0]+k-1; //Calculate when the current window of k should end if we start at the ith coin interval's start
            boolean inInterval = false; //This tracks whether we're inside an interval or we're in the space in between intervals
            while(intervalEnd>curr[1]) //While the end of the k window is greater than the end of the current coin interval
            {
                currCoins += (long)(curr[1]-curr[0]+1)*curr[2]; //Add all the coins in this interval to our sliding window counter
                j++; //Increment to the next interval of coins
                if(j>=coins.length) //If we've gone out of bounds, break 
                {
                    inInterval = true;
                    break;
                }
                curr = coins[j]; //Else, get the next interval of coins
                if(curr[0]>intervalEnd) //If the start of this interval is greater than the end of the current k window, then that means we're in between the start and end of 2 intervals
                {
                    inInterval = true;
                    break;
                }
            }
            if(!inInterval) //Only when we're in an interval and when j isn't out of bounds do we calculate the partial coins we've gathered
            {
                maxCoins = Math.max(maxCoins, currCoins+(long)(intervalEnd - curr[0] + 1) * curr[2]); //We get the max of the currCoins (all the full intervals we've covered) + the partial coins of the current interval j the window k goes into
            }
            maxCoins = Math.max(maxCoins, currCoins); //Get the max in the case we're in between intervals or j is out of bounds
            if(j>i) //Only when we actually exhaust a full interval's worth of coins do we subtract all of the current coin interval i's coins from currCoins 
            //This is the sliding window part, because we want to try every possible coin interval's start
            //By subtracting the full interval i's worth of coins, we can go to i+1 without having to recalculate, and we can start back where the previous interval ended off at j
            {
                currCoins-=(long)(coins[i][1]-coins[i][0]+1)*coins[i][2];
            }
        }
        //This does the same thing except treats the end of every coin interval as the end of the k window and goes inward 
        currCoins = 0;
        j = coins.length-1;
        for(int i = coins.length-1; i>=0; i--)
        {
            if(j>i)
            {
                j = i;
            }
            if(j<0)
            {
                break;
            }
            int[] curr = coins[j];
            long intervalEnd = (long)coins[i][1]-k+1;
            boolean inInterval = false;
            while(intervalEnd<curr[0])
            {
                currCoins += (long)(curr[1]-curr[0]+1)*curr[2];
                j--;
                if(j<0)
                {
                    break;
                }
                curr = coins[j];
                if(curr[1]<intervalEnd)
                {
                    inInterval = true;
                    break;
                }
            }
            if(!inInterval && j>=0)
            {
                maxCoins = Math.max(maxCoins, currCoins+(long)(curr[1] - intervalEnd+1) * curr[2]);
            }
            maxCoins = Math.max(maxCoins, currCoins);
            if(j<i)
            {
                currCoins-=(long)(coins[i][1]-coins[i][0]+1)*coins[i][2];
            }
        }
        return maxCoins;
    }
}
