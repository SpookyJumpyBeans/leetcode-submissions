// 767. Reorganize String
// https://leetcode.com/problems/reorganize-string/
// Medium | Java | Accepted 2026-12-17
// Runtime 4 ms | Memory 42.6 MB

class Solution {
    public String reorganizeString(String s) {
        int[] counts = new int[26]; //Count how many occurrences of each character there is
        for(int i = 0; i<s.length(); i++)
        {
            int ind = s.charAt(i)-'a';
            counts[ind]++;
            if(counts[ind]>(s.length()+1)/2) //The rule is, if one character appears more than s.length()+1 divided by 2 times, it is impossible to separate out all the occurrences of this character
            {
                return "";
            }
        }
        PriorityQueue<int[]> sorted = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0])); 
        for(int i = 0; i<26; i++) //Rank all the occurrences of every character from most frequent to least
        {
            if(counts[i]>0)
            {
                sorted.add(new int[]{counts[i], i});
            }
        }
        StringBuilder ans = new StringBuilder();
        //To ensure we don't repeat a character, we add it back to the priority queue after one full iteration of another character
        int prev = 0; //Stores the character we are withholding from the queue for 1 iteration
        int prevC = 0; //Stores the count of the character we are withholding
        int iteration = 0;
        while(!sorted.isEmpty())
        {
            int[] curr = sorted.poll(); //Poll the most frequent character
            ans.append((char)(curr[1]+'a')); //Add it to the string
            int countA = curr[0]-1; //Decrement the count of this character
            if(iteration==1) //If the previous character has waited a full iteration
            { 
                if(prevC!=0) //And the count of the previous character isn't 0
                {
                    sorted.add(new int[]{prevC, prev}); //Add the previous character back to the queue
                }
                iteration = 0; //Set the iteration counter back to 0
            }
            iteration++;
            prev = curr[1]; //Set the current character to the be the withheld character
            prevC = countA;
        }
        return ans.toString();
    }
}
