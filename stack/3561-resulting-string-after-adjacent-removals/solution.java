// 3561. Resulting String After Adjacent Removals
// https://leetcode.com/problems/resulting-string-after-adjacent-removals/
// Medium | Java | Accepted 2026-12-06
// Runtime 2383 ms | Memory 50.4 MB

class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        stack.push(s.charAt(0)); 
        for(int i = 1; i<s.length(); i++)
        {
            if(stack.isEmpty()) //If the stack is empty, add the current element to the stack
            {
                stack.push(s.charAt(i));
                continue;
            }
            int curr = stack.peek() - 'a'; //Get the element on the stack (the element to the left of the current element)
            int next = s.charAt(i) - 'a'; //Get the element
            if((curr+1)%26==next || (next+1)%26==curr) //Compare to see if they're consecutive
            {
               stack.pop(); //pop the stack
            }
            else
            {
                stack.push(s.charAt(i)); //If they aren't, add the current element to the stack
            }
        }
        StringBuilder bs = new StringBuilder();
        while(!stack.isEmpty())
        {
            bs.insert(0, stack.pop());
        }
        return bs.toString();
    }
}
