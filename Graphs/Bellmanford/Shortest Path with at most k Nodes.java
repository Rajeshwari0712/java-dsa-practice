/*
GFG : Shortest Path with at most k Nodes
Bellman-Ford – Execution Summary
1. Initialize dist[] with infinity and set dist[src] = 0.
2. Perform k+1 iterations because at most k intermediate nodes means at most k+1 edges.
3. Create a copy of dist[] into temp[] at the beginning of each iteration.
4. Traverse all edges and check whether a shorter path exists using the previous dist[].
5. If a shorter path is found, update temp[v] with the new distance.
6. After processing all edges, assign dist = temp.
7. After all iterations, return dist[dst]. If it is still infinity, return -1.
*/

class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        // code here
        int dist[] = new int[V];
                Arrays.fill(dist, Integer.MAX_VALUE);
                dist[src] = 0;

                // At most k intermediate nodes = k+1 edges
                for(int i = 0; i <= k; i++) {

                    int temp[] = dist.clone();

                    for(int j = 0; j < edges.length; j++) {

                        int u = edges[j][0];
                        int v = edges[j][1];
                        int wt = edges[j][2];

                        if(dist[u] != Integer.MAX_VALUE &&
                           dist[u] + wt < temp[v]) {

                            temp[v] = dist[u] + wt;
                        }
                    }

                    dist = temp;
                }

                return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
        
    }
}
