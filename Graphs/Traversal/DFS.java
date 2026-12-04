
//GFG : DFS of Graph
class Solution {
    private void dfs(ArrayList<ArrayList<Integer>> adj,boolean vis[],ArrayList<Integer> ans,int v) {
        ans.add(v);
        vis[v]=true;
        for(int i=0;i<adj.get(v).size();i++) {
            int node = adj.get(v).get(i);
            if(!vis[node]) {
                dfs(adj,vis,ans,node);
            }
        }
    }
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        boolean vis[] = new boolean[adj.size()];
        Arrays.fill(vis,false);
        ArrayList<Integer> ans = new ArrayList<>();
        dfs(adj,vis,ans,0);
        return ans;
    }
}
