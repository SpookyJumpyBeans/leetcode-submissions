// 12. Integer to Roman
// https://leetcode.com/problems/integer-to-roman/
// Medium | Java | Accepted 2026-12-17
// Runtime 8 ms | Memory 45.8 MB

class Solution {
    public String intToRoman(int num) {
        int i = 0;
        StringBuilder ans = new StringBuilder();
        //Built it backward then reversed it
        //Better way is to subtract the M, CM, D, CD, C, XC, L, XL, X, IX, V, IV, I from num while num is >= to that value
        while(num>0)
        {
            if(i==0) //One's place
            {
                if(num%10==4)
                {
                    ans.append("VI");
                }
                if(num%10==9)
                {
                    ans.append("XI");
                }
                if(num%10>=5 && num%10!=9)
                {
                    ans.repeat("I", num%10%5);
                    ans.append("V");
                }
                if(num%10<4)
                {
                    ans.repeat("I", num%10);
                }
            }
            if(i==1) //Ten's place
            {
                if(num%10==4)
                {
                    ans.append("LX");
                }
                if(num%10==9)
                {
                    ans.append("CX");
                }
                if(num%10>=5 && num%10!=9)
                {
                    ans.repeat("X", num%10%5);
                    ans.append("L");
                }
                if(num%10<4)
                {
                    ans.repeat("X", num%10);
                }
            }
            if(i==2) //Hundrendth's place
            {
                if(num%10==4)
                {
                    ans.append("DC");
                }
                if(num%10==9)
                {
                    ans.append("MC");
                }
                if(num%10>=5 && num%10!=9)
                {
                    ans.repeat("C", num%10%5);
                    ans.append("D");
                }
                if(num%10<4)
                {
                    ans.repeat("C", num%10);
                }
            }
            if(i==3) //Thousandth's place
            {
               ans.repeat("M", num%10);
            }
            i++;
            num/=10;
        }
        return ans.reverse().toString();
    }
}
