// 3927. Minimize Array Sum Using Divisible Replacements
// https://leetcode.com/problems/minimize-array-sum-using-divisible-replacements/
// Medium | Java | Accepted 2026-12-21
// Runtime 185 ms | Memory 131.4 MB

class Solution {
    public long minArraySum(int[] nums) {
        //Iterate through all possible divisors starting from 1 to 100000
        //Keep a frequency tracker of all the values in nums
        //If a multiple of a divisor exists in nums (freq[n * divisor] > 0, where n >= 2), then we can set the freq of that multiple to 0 and add all its occurrences to the divisor's count
        int[] freq = new int[100001];
        for(int i : nums)
        {
            freq[i]++;
        }
        for(int i = 1; i<100001; i++)
        {
            if(freq[i]==0)
            {
                continue;
            }
            for(int j = i*2; j<100001; j+=i) //Go through all the multiples of a divisor
            {
                if(freq[j]>0) //If a mulitple exists
                {
                    freq[i]+=freq[j]; //Transfer all its occurrences to the divisor's (reduces the total cost greedibly by starting with the smallest value and going up)
                    freq[j] = 0;
                }
            }
        }
        long cost = 0;
        for(int i = 1; i<100001; i++) //Find the cost at the end
        {
            cost += (long)freq[i] * i;
        }
        return cost;
    }
}
