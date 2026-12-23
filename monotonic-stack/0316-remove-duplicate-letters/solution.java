// 316. Remove Duplicate Letters
// https://leetcode.com/problems/remove-duplicate-letters/
// Medium | Java | Accepted 2026-12-22
// Runtime 5 ms | Memory 44.2 MB

class Solution {
    public String removeDuplicateLetters(String s) {
        int[] freq = new int[26]; //Keep track of the frequency of characters
        Set<Character> set = new HashSet<>(); //Keep track of whether the character is already on the stack
        Stack<Character> stack = new Stack<>(); //This stack is a monotonic stack, so the top element is lexicographically less than the elements below it
        for(char c : s.toCharArray()) //Get the frequencies of all characters
        {
            freq[c-'a']++;
        }
        for(int i = 0; i<s.length(); i++)
        {
            //The intuition is that to improve a string lexicographically, pop the top element of the stack while the current element is lexicographically smaller than it only if the top element on the stack appears later in the string as well as the stack doesn't already contain the current element
            while(!stack.isEmpty() && stack.peek()>s.charAt(i) && freq[stack.peek()-'a']>0 && !set.contains(s.charAt(i))) 
            { 
                char temp = stack.pop();
                set.remove(temp); //Remove the element from the set because it's not on the stack anymore
            }
            freq[s.charAt(i)-'a']--; //We decrement the frequency of an element every iteration because we can't use the element anymore in the next iteration
            if(set.add(s.charAt(i))) //If the element isn't already on the stack
            {
                stack.push(s.charAt(i)); //Push the elemnt onto the stack
            }
        }
        //The answer is the stack reversed
        StringBuilder ans = new StringBuilder();
        while(!stack.isEmpty())
        {
            ans.insert(0, stack.pop());
        }
        return ans.toString();
    }
}
