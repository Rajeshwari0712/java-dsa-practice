/*
Hey building intution is a bit tricky for this problem .
So don't worry if you are unable to solve this later.
Here the idea is that we store the topological order of the nodes in the graph int the 1st step.
Later we will reverse the edges of all nodes.
This is necessary bcz we will be able to find the cycles even if the edges are reversed.
Coming to why we store in topological sort is that we will first traverse the parent and then go to child to check if there are any other cycles present in child.
But our dfs does not allow that bcz we won't be stopping at our cycle participation by parent bcz we will visit all child nodes.
So the topsort helps us to first traverse parent nodes and then child.
*/ 

/*********************************************************************GFG Count strongly connected componets ****************************************************************/

class Solution {
    private void TSort(ArrayList<ArrayList<Integer>> adj,Stack<Integer> st,boolean vis[],int u) {
        vis[u] = true;
        for(int i=0;i<adj.get(u).size();i++) {
            int node = adj.get(u).get(i);
            if(!vis[node]) {
                TSort(adj,st,vis,node);
            }
        }
        st.push(u);
    }
    
    private void kosaraju(ArrayList<ArrayList<Integer>> al,boolean vis[],int u) {
        vis[u]=true;
        for(int i=0;i<al.get(u).size();i++) {
            int node = al.get(u).get(i);
            if(!vis[node]) {
                kosaraju(al,vis,node);
            }
        }
    }
    
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        // code here
        boolean vis[] = new boolean[adj.size()];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<vis.length;i++) {
            if(!vis[i]) {
                TSort(adj,st,vis,i);
            }
        }
        
        ArrayList<ArrayList<Integer>> al = new ArrayList<>();
        
        for(int i=0;i<adj.size();i++) {
            al.add(new ArrayList<>());
        }
        
        for(int i=0;i<adj.size();i++) {
            for(int node : adj.get(i)) {
                al.get(node).add(i);
            }
        }
        
        int cn = 0;
        Arrays.fill(vis,false);
        while(!st.isEmpty()) {
            int node = st.pop();
            if(!vis[node]) {
               kosaraju(al,vis,node);
               cn++;
            }
        }
        return cn;
        
    }
}
