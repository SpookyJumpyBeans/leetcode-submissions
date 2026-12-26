// 1431. Kids With the Greatest Number of Candies
// https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
// Easy | Java | Accepted 2026-12-25
// Runtime 1 ms | Memory 43.6 MB

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        for(int i : candies)
        {
            max = Math.max(i, max);
        }
        List<Boolean> res = new ArrayList<>();
        for(int i : candies)
        {
            res.add(i+extraCandies >= max);
        }
        return res;
    }
}
