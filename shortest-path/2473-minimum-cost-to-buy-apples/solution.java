// 2473. Minimum Cost to Buy Apples
// https://leetcode.com/problems/minimum-cost-to-buy-apples/
// Medium | Java | Accepted 2026-12-29
// Runtime 382 ms | Memory 47.2 MB

class Solution {
    public record Edge(int end, int weight){};
    public long[] minCost(int n, int[][] roads, int[] appleCost, int k) {
        //Run Dijkstra's on every city and store the cost to go to that city and back to the starting city
        List<Edge>[] graph = new ArrayList[n+1];
        for(int i = 0; i<=n; i++)
        {
            graph[i] = new ArrayList<>();
        }
        for(int[] r : roads)
        {
            graph[r[0]].add(new Edge(r[1], r[2]));
            graph[r[1]].add(new Edge(r[0], r[2]));
        }
        long[] ans = new long[n];
        for(int i = 1; i<=n; i++)
        {
            PriorityQueue<long[]> bfs = new PriorityQueue<>((a, b)->Long.compare(a[1], b[1]));
            long[] dij = new long[n+1];
            Arrays.fill(dij, Long.MAX_VALUE);
            bfs.add(new long[]{i, 0});
            dij[i] = appleCost[i-1];
            while(!bfs.isEmpty())
            {
                long[] temp = bfs.poll();
                int curr = (int)temp[0];
                long dist = temp[1];
                if(dist*(1+k)+appleCost[curr-1]>dij[curr])
                {
                    continue;
                }
                List<Edge> neigh = graph[curr];
                for(Edge e : neigh)
                {
                    int edgeW = e.weight();
                    int edgeN = e.end();
                    long newD = (dist + edgeW)*(1+k) + appleCost[edgeN-1];
                    if(newD<dij[edgeN])
                    {
                        dij[edgeN] = newD;
                        bfs.add(new long[]{edgeN, dist+edgeW});
                    }
                }
            }
            long best = Long.MAX_VALUE;
            for(int j = 1; j<=n; j++)
            {   
                best = Math.min(best, dij[j]);
            }
            ans[i-1] = best;
        }
        return ans;
    }
}
