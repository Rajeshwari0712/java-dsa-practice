//GFG : Bellman Ford
//Read theory before writing code.
class Solution {
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {
        // code here
        int res[] = new int[V];
        Arrays.fill(res,100000000);
        res[src]=0;
        for(int i=1;i<=V-1;i++) {
            for(int j=0;j<edges.length;j++) {
                int u = edges[j][0];
                int v = edges[j][1];
                int w = edges[j][2];
                if(res[u]!=100000000) {
                    if((res[u]+w)<res[v]) {
                        res[v]=res[u]+w;
                    }
                }
            }
        }
        
        boolean flag = false;
        for(int j=0;j<edges.length;j++) {
                int u = edges[j][0];
                int v = edges[j][1];
                int w = edges[j][2];
                if(res[u] != 100000000 && res[u] + w < res[v]) {
                    flag = true;
                    break;
                }
        }
        
        ArrayList<Integer> ans = new ArrayList<>();
        if(flag) {
        ans.add(-1);  
        return ans;
        }
            
        for(int i=0;i<res.length;i++) {
            ans.add(res[i]);
        }
        
        return ans;
    }
}
