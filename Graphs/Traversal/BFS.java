//GFG : BFS of a graph

class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        boolean vis[] = new boolean[adj.size()];
        Arrays.fill(vis,false);
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        vis[0]=true;
        ArrayList<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()) {
            int curr = q.poll();
            ans.add(curr);
            for(int i=0;i<adj.get(curr).size();i++) {
                int node = adj.get(curr).get(i);
                if(!vis[node]) {
                q.offer(node);
                vis[node]=true;
                }
            }
        }
        return ans;
    }
}
//we have to mark the node before adding it to the queue bcz if we make it visited only when we poll it, we might add it multiple times as it is unvisted.
