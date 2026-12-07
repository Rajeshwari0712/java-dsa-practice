// GFG : Dijkstra Algorithm 
/*
1. Initialize all nodes with infinite distance in res array (res[]).
2. Make the dist from src to src as 0.
3. add {src,0} to pq
4. at each step pop the node with shortest distance from all the available nodes in pq .
5. Traverse all its neghbouring nodes and if it's cummulative dists are less than the dist available in res array and this new dist 
in res array and add the new node and its cummulative dist in pq.
6. perform this until all nodes are popped from pq.
*/

/*
Time Complexity: \(O((V+E)\log E)\), commonly simplified to \(O((V+E)\log V)\) for a simple graph.

Space Complexity: \(O(V+E)\) including the adjacency list; auxiliary space is \(O(V+E)\) in the worst case.
*/

class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
        // code here
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1]-b[1]);
        int res[] = new int[adj.size()];
        Arrays.fill(res,Integer.MAX_VALUE);
        res[src]= 0;
        pq.offer(new int[]{src,0});
        while(!pq.isEmpty()) {
            int curr[] = pq.poll();
            int u = curr[0];
            int dist = curr[1];
            for(int i=0;i<adj.get(u).size();i++) {
                int node = adj.get(u).get(i).get(0);
                int d = adj.get(u).get(i).get(1);
                if((dist+d)<res[node]) {
                    res[node]=dist+d;
                    pq.offer(new int[]{node,dist+d});
                }
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<res.length;i++) {
            ans.add(res[i]);
        }
        return ans;
    }
}
