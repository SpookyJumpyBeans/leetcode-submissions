// 3732. Maximum Product of Three Elements After One Replacement
// https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
// Medium | Java | Accepted 2026-12-12
// Runtime 5 ms | Memory 96.5 MB

class Solution {
    public long maxProduct(int[] nums) {
        //Get the two largest absolute valued numbers from num 
        //We can absolute value negative numbers because:
        //2 negatives make a positive and we can make the last number 100000
        //1 negative and a positive make a negative and we can make the last number -100000 to make the result positive
        //2 positives and we can make the last number 100000
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(int i : nums)
        {
            if(Math.abs(i)>max1)
            {
                max2 = max1;
                max1 = Math.abs(i);
            }
            else if(Math.abs(i)>max2)
            {
                max2 = Math.abs(i);
            }
        }
        return (long) max1 * (long) max2 * 100000;
    }
}
