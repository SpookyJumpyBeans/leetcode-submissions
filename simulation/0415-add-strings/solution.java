// 415. Add Strings
// https://leetcode.com/problems/add-strings/
// Easy | Java | Accepted 2026-12-29
// Runtime 4 ms | Memory 44.5 MB

class Solution {
    public String addStrings(String num1, String num2) {
        int p1 = num1.length()-1;
        int p2 = num2.length()-1;
        int carry = 0;
        StringBuilder ans = new StringBuilder();
        while(p1>=0 || p2>=0 || carry!=0)
        {
            int n1 = p1>=0 ? num1.charAt(p1) - '0' : 0;
            int n2 = p2>=0 ? num2.charAt(p2) - '0' : 0;
            int sum = n1 + n2 + carry;
            int digit = sum%10;
            carry = sum/10;
            ans.insert(0, digit);
            p1--;
            p2--;
        }
        return ans.toString();
    }
}
