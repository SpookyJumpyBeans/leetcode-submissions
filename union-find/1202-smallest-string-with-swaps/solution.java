// 1202. Smallest String With Swaps
// https://leetcode.com/problems/smallest-string-with-swaps/
// Medium | Java | Accepted 2026-12-02
// Runtime 93 ms | Memory 101.7 MB

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length(); 
        //Make an undirected graph of the pairs of indices that we can swap
        //We basically want to find all the indices and characters affected by one pair of swaps 
        //Traverse using BFS for every index to see all the characters and other indices that we can swap around 
        //Sort the list of indices and characters to minimize the lexicographically smallest character
        //Replace every character in the original string with the newly sorted characters at their sorted index positions
        //Leave the characters that can never be swapped alone
        ArrayList<Integer>[] adj = new ArrayList[n];
        for(int i = 0; i<n; i++)
        {
            adj[i] = new ArrayList<>();
        }
        for(List<Integer> p : pairs) //Create adjacency list
        {
            int from = p.get(0);
            int to = p.get(1);
            adj[from].add(to);
            adj[to].add(from);
        }
        Set<Integer> visited = new HashSet<>(); //Keeps track of indices we've already visited
        char[] ss = s.toCharArray(); //Convert the string to a char array
        for(int i = 0; i<n; i++)
        {
            if(!visited.add(i) || adj[i].isEmpty()) //If we've already visited this index or this index can't be swapped, continue
            { 
                continue;
            }
            Queue<Integer> bfs = new ArrayDeque<>(); 
            List<Integer> indices = new ArrayList<>();
            List<Character> chars = new ArrayList<>();
            bfs.add(i);
            indices.add(i);
            chars.add(s.charAt(i));
            while(!bfs.isEmpty())
            {
                int curr = bfs.poll();
                List<Integer> neigh = adj[curr]; //Get all the possible indices we can swap this current index with
                for(int neighbor : neigh)
                {
                    if(visited.add(neighbor)) //If we haven't explored put it on the queue
                    {
                        bfs.add(neighbor);
                        indices.add(neighbor);
                        chars.add(s.charAt(neighbor));
                    }
                }
            }
            Collections.sort(chars);
            Collections.sort(indices);
            for(int j = 0; j<chars.size(); j++) 
            {
                ss[indices.get(j)] = chars.get(j); //Replace the smallest index with the lexicographically smallest character
            } 
        }
        return new String(ss);
    }
}
