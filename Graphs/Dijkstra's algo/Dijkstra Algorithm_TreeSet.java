// GFG : Dijkstra Algorithm

/*
Dijkstra using TreeSet – Working Steps
1. Initialize all distances to Integer.MAX_VALUE and source distance to 0.
2. Insert {0, src} into TreeSet.
3. Extract the node with the minimum distance using pollFirst().
4. Visit all its adjacent nodes and calculate the new distance (dist + weight).
5. If the new distance is smaller than the existing distance:
   - Remove the node's previous {distance, node} pair from TreeSet (if present).
   - Update its distance in the res[] array.
   - Insert the updated {distance, node} pair into TreeSet.
6. Repeat until TreeSet becomes empty.
7. Return the res[] array as an ArrayList.
*/
        

      
class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {

        TreeSet<int[]> st = new TreeSet<>((a,b)-> {
            if(a[0]!=b[0])
            return Integer.compare(a[0],b[0]);
            return Integer.compare(a[1],b[1]);
        });
        
        ArrayList<Integer> ans = new ArrayList<>();
        
        int res[] = new int[adj.size()];
        Arrays.fill(res,Integer.MAX_VALUE);
        res[src]=0;
        
        st.add(new int[]{0,src});
        while(!st.isEmpty()) {
            int curr[] = st.pollFirst();
            int u = curr[1];
            int dist = curr[0];
            for(int i=0;i<adj.get(u).size();i++) {
                int node = adj.get(u).get(i).get(0);
                int d = adj.get(u).get(i).get(1);
                if((dist+d)<res[node]) {
                    
                    if(res[node] != Integer.MAX_VALUE)
                    st.remove(new int[]{res[node],node});

                    res[node]=dist+d;
                    st.add(new int[]{dist+d,node});
                }
            }
        }
        
        for(int i=0;i<adj.size();i++) {
            ans.add(res[i]);
        }
        return ans;
    }
}
