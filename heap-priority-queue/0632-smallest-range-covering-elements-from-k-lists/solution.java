// 632. Smallest Range Covering Elements from K Lists
// https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/
// Hard | Java | Accepted 2026-12-21
// Runtime 113 ms | Memory 85.1 MB

class Solution {
    /*
     * Intuition:
     * To cover at least one element from each of the k sorted lists with the
     * smallest range [a, b], maintain a "window" of k elements (one per list).
     *
     * Since every list is sorted in non-decreasing order, advancing any list
     * other than the one holding the current `min` cannot raise `min` and can
     * only keep or raise `max`—so it can never shrink the range. Therefore, the
     * only move that can potentially improve the range is advancing the list
     * that currently holds `min`.
     *
     * Using a min-heap (PriorityQueue) lets us grab and replace the current
     * `min` in O(log k) time while tracking the running `max` in O(1) time.
     * The moment the list holding `min` runs out of elements, `min` can no
     * longer increase, so no better range is possible and we stop.
     */
    public int[] smallestRange(List<List<Integer>> nums) {
        int min = Integer.MAX_VALUE;
        // Min-heap storing {value, listIndex, elementIndex}, ordered by value
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int max = Integer.MIN_VALUE;
        int[] best = new int[2];
        best[0] = 0;
        best[1] = Integer.MAX_VALUE;
        boolean flag = true;

        // Seed the heap with the first element from every list and track the initial max
        for (int i = 0; i < nums.size(); i++) {
            List<Integer> curr = nums.get(i);
            pq.add(new int[]{curr.get(0), i, 0});
            if (curr.get(0) > max) {
                max = curr.get(0);
            }
        }

        // Pull the initial smallest element to establish our first valid range [min, max]
        int[] minArr = pq.poll();
        min = minArr[0];
        best[0] = min;
        best[1] = max;

        while (flag) {
            // If the list containing the current min is exhausted, we can't raise min
            // any further; any future range would still be anchored at this min or lower
            if (minArr[2] + 1 >= nums.get(minArr[1]).size()) {
                return best;
            }

            // Update the running max if the next element from that list is larger
            if (nums.get(minArr[1]).get(minArr[2] + 1) > max) {
                max = nums.get(minArr[1]).get(minArr[2] + 1);
            }

            // Push the next element from the same list into the heap
            pq.add(new int[]{nums.get(minArr[1]).get(minArr[2] + 1), minArr[1], minArr[2] + 1});

            // Pop the new global min across all k current list pointers
            minArr = pq.poll();
            min = minArr[0];

            // Update best if the new range is strictly smaller, or tied with a smaller start
            if (max - min < best[1] - best[0] || (max - min == best[1] - best[0] && min < best[0])) {
                best[0] = min;
                best[1] = max;
            }
        }
        return best;
    }
}
