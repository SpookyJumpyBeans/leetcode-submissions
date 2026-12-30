// 1443. Minimum Time to Collect All Apples in a Tree
// https://leetcode.com/problems/minimum-time-to-collect-all-apples-in-a-tree/
// Medium | Java | Accepted 2026-12-29
// Runtime 13 ms | Memory 82.6 MB

class Solution {
    ArrayList<Integer>[] graph;
    
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        // Step 1: Initialize the adjacency list for our graph
        graph = new ArrayList[n];
        for(int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        // Step 2: Build the tree bidirectionally since edges can be given in any order
        for(int i = 0; i < edges.length; i++) {
            int[] e = edges[i];
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }
        
        // Step 3: Start DFS from node 0. Pass -1 as the parent since the root has no parent.
        return recurse(0, -1, hasApple);
    }

    public int recurse(int curr, int parent, List<Boolean> hasApple) {
        ArrayList<Integer> neigh = graph[curr];
        int tot = 0; // Total time spent in the current node's subtree
        
        for(int i = 0; i < neigh.size(); i++) {
            // Prevent the DFS from traveling backwards up the tree to the node we just came from
            if(neigh.get(i) != parent) {
                
                // Recursively calculate the time needed to collect apples in the child's subtree
                int res = recurse(neigh.get(i), curr, hasApple);
                
                // Case 1: Apples were found deeper in this child's subtree.
                // We add the time spent in the subtree (res) PLUS 2 seconds to travel 
                // to this child and back (1 second down, 1 second up).
                if(res > 0) {
                    tot += res + 2;
                }
                // Case 2: No apples deeper down (res == 0), BUT the child itself has an apple.
                // We just need 2 seconds to travel to this child and back to grab its apple.
                else if(hasApple.get(neigh.get(i))) {
                    tot += 2;
                }
                // Case 3 (Implicit): res == 0 AND the child has no apple.
                // We do nothing (tot += 0) because there's no reason to visit this branch.
            }
        }
        
        return tot; // Return the total time required for this subtree up to the parent
    }
}
