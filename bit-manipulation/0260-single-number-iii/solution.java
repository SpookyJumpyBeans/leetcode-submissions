// 260. Single Number III
// https://leetcode.com/problems/single-number-iii/
// Medium | Java | Accepted 2026-12-23
// Runtime 4 ms | Memory 47.8 MB

class Solution {
    public int[] singleNumber(int[] nums) {
        //XOR all the numbers in num together
        //All duplicate numbers will xor to 0
        //The two single numbers xor'd together will be what the result of the xor
        //Find the location of the first set bit in the xor
        //Go through nums and check if an element & with the first set bit mask gives 0 or something else
        //Put numbers that give 0 in one list and numbers that give something else in another
        //This will separate the two single numbers because to get an xor that isn't 0, the numbers have to differ at the set bit (one has to have a 0 there and the other has to have a 1 there)
        //XOR the numbers in their respective list together to get the two single numbers
        //All duplicates will be in the same list and they will all xor to 0
        if(nums.length==2)
        {
            return nums;
        }
        int res = 0;
        for(int i : nums)
        {
            res ^= i;
        }
        ArrayList<Integer> group0 = new ArrayList<>();
        ArrayList<Integer> group1 = new ArrayList<>();
        int ones = res & -res; //Finds the location of the first 1;
        for(int i : nums)
        {
            if((i & ones ) != 0)
            {
                group1.add(i);
            }
            else
            {
                group0.add(i);
            }
        }
        int elem1 = 0;
        int elem2 = 0;
        for(int g1 : group1)
        {
            elem1^=g1;
        }
        for(int g2 : group0)
        {
            elem2^=g2;
        }
        return new int[]{elem1, elem2};
    }
}
