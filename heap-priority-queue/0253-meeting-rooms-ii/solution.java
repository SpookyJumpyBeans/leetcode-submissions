// 253. Meeting Rooms II
// https://leetcode.com/problems/meeting-rooms-ii/
// Medium | Java | Accepted 2026-12-17
// Runtime 8 ms | Memory 48.2 MB

class Solution {
        /*
        int[] diff = new int[1000001];
        //Used a difference array and then built a prefix sum and found the max number of rooms needed
        for(int[] i : intervals)
        {
            diff[i[0]]++;
            diff[i[1]]--;
        }
        int sum = 0;
        int max = 0;
        for(int i = 0; i<diff.length; i++)
        {
            sum += diff[i];
            max = Math.max(sum, max);
        }
        return max;
    */
    public int minMeetingRooms(int[][] intervals) {
        //Min Heap solution
        Arrays.sort(intervals, (a, b)->Integer.compare(a[0], b[0])); //Sort by start time increasing
        PriorityQueue<Integer> endings = new PriorityQueue<>(); //Sort by end time increasing 
        for(int[] i : intervals) 
        {
            if(!endings.isEmpty() && i[0]>=endings.peek()) //If the room that ends the soonest ends before the start of the current interval, we can reuse the same room
            {
                endings.poll(); //Poll the meeting that ended before the start of the current interval
            }
            endings.add(i[1]); //Add the ending of the current interval to the heap
            //We always add the ending of the current interval to the priority queue
            //If a meeting gets reused, the size of the priority queue stays the same
            //If there isn't enough rooms (the meeting that ends the soonest ends after the current interval's start), then we increase the size of the priority queue (increasing the number of rooms)
        }
        return endings.size();
    }
}
