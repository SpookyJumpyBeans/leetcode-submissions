// 2053. Kth Distinct String in an Array
// https://leetcode.com/problems/kth-distinct-string-in-an-array/
// Easy | Java | Accepted 2026-12-30
// Runtime 7 ms | Memory 46.3 MB

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for(String s : arr)
        {
            map.merge(s, 1, Integer::sum);
        }
        for(String s : arr)
        {
            if(map.get(s)==1)
            {
                k--;
                if(k==0)
                {
                    return s;
                }
            }
        }
        return new String();
    }
}
