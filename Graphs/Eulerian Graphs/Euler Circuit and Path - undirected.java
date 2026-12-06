//GFG : Euler Circuit and Path

//Read theory before going to the qn

class Solution {
    private void isConnected(boolean vis[],ArrayList<ArrayList<Integer>> adj,int u) {
        vis[u]=true;
        for(int i=0;i<adj.get(u).size();i++) {
            int node = adj.get(u).get(i);
            if(!vis[node]) {
                isConnected(vis,adj,node);
            }
        }
    }
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        // code here
        boolean vis[] = new boolean[adj.size()];
        Arrays.fill(vis,false);
        
        int nonZeroDegreeVertex = 0;
        
        for(int i=0;i<adj.size();i++) {
            if(adj.get(i).size()!=0) {
                nonZeroDegreeVertex=i;
                break;
            }
        }
        isConnected(vis,adj,nonZeroDegreeVertex);
        
        for(int i=0;i<vis.length;i++) {
            if(adj.get(i).size()!=0 && !vis[i])
            return 0;
        }
        
        int odd = 0;
        for(int i=0;i<adj.size();i++) {
            if(adj.get(i).size()%2!=0)
            odd++;
        }
        if(odd==0)
        return 2;
        if(odd==2)
        return 1;
        return 0;
    }
}
