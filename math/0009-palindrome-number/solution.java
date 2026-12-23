// 9. Palindrome Number
// https://leetcode.com/problems/palindrome-number/
// Easy | Java | Accepted 2026-12-22
// Runtime 16 ms | Memory 45.7 MB

class Solution {
    public boolean isPalindrome(int x) {
        if(x<0)
        {
            return false;
        }
        //Reverse the number and check if it equals x
        int temp = x;
        int rev = 0;
        while(x>0)
        {
            rev = rev*10 + x%10;
            x/=10;
        }
        return rev==temp;
    }
}
