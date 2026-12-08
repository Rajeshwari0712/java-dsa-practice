// GFG : Minimum Spanning Tree
// clearly read theory before solving the problem

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> Integer.compare(a[0],b[0]));
        boolean vis[] = new boolean[adj.size()];
        Arrays.fill(vis,false);
        int res = 0;
        pq.offer(new int[]{0,-1,0});
        while(!pq.isEmpty()) {
            int curr[] = pq.poll();
            int dist = curr[0];
            int u = curr[1];
            int v = curr[2];
            if(!vis[v]) {
                vis[v]=true;
                res+=dist;
                for(int i=0;i<adj.get(v).size();i++) {
                    int node = adj.get(v).get(i).get(0);
                    int d = adj.get(v).get(i).get(1);
                    if(!vis[node]) {
                        pq.offer(new int[]{d,v,node});
                    }
                }
            }
        }
        return res;
    }
}
