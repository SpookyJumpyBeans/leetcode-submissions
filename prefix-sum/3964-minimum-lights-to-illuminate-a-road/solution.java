// 3964. Minimum Lights to Illuminate a Road
// https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/
// Medium | Java | Accepted 2026-12-28
// Runtime 12 ms | Memory 193.4 MB

class Solution {
    public int minLights(int[] lights) {
        //Make a difference array to see all the intervals covered by the lights we already have
        int[] diff = new int[lights.length+1];
        for(int i = 0; i<lights.length; i++)
        {
            if(lights[i]>0)
            {
                diff[Math.max(0, i-lights[i])]++;
                diff[Math.min(lights.length, i+lights[i]+1)]--;
            }
        }
        //Instead of building a prefix sum array on the difference array, just use a running sum tracker
        //If the sum is currently < 0, that means the current index is being covered by a light
        //For any stretches of 0, that means we need at least 1 light
        int currSum = 0;
        int currZ = 0;
        int add = 0;
        for(int i = 0; i<lights.length; i++)
        {
            currSum+=diff[i];
            if(currSum==0) //If the currSum == 0, increment how many contiguous zeros we've seen
            {
                currZ++;
            }
            else //When we hit an element that results in currSum being less than 0 in the difference array, this means that this element is currently covered
            //Calculate how many lights we need to cover the contiguous zeros we saw before this covered element
            {
                int req = currZ/3; //A light can cover 3 uncovered spaces optimally
                if(currZ%3!=0) //If there is any remainder after dividing by 3, just add one extra light
                {
                    add+=1;
                }
                add+=req; 
                currZ = 0; //Reset the contiguous zeros tracker
            }
        }
        //Do the calculation at the end in case we reach the end of the array and have contiguous zeros
        int req = currZ/3;
        if(currZ%3!=0)
        {
            add+=1;
        }
        add+=req;
        return add;
    }
}
