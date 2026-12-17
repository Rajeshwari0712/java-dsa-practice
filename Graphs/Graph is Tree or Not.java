class Solution {
    private boolean dfs(int parent,int u,List<List<Integer>> adj,boolean vis[]) {
        vis[u] = true;
        for(int i=0;i<adj.get(u).size();i++) {
            int node = adj.get(u).get(i);
            if(!vis[node]) {
            if(dfs(u,node,adj,vis))
            return true;
            }
            else if(node!=parent)
            return true;
        }
        return false;
    }
    public boolean isTree(int V, int[][] edges) {
        // code here
        
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++) {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean vis[] = new boolean[V];
        if(dfs(-1,0,adj,vis)) {
            //System.out.println("here");
            return false;
        }
        for(int i=0;i<vis.length;i++) {
            if(!vis[i])
            return false;
        }
        return true;
        
    }
}
