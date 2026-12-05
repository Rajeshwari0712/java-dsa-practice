// GFG


class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        ArrayList<TreeSet<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            ans.add(new TreeSet<>());
        }

        int inDegree[] = new int[n];

        for(int i = 0; i < n; i++) {
            for(int node : adj.get(i)) {
                inDegree[node]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++) {
            if(inDegree[i] == 0) {
                q.offer(i);
            }
        }

        while(!q.isEmpty()) {
            int curr = q.poll();

            for(int node : adj.get(curr)) {
                ans.get(node).addAll(ans.get(curr));
                ans.get(node).add(curr);

                inDegree[node]--;

                if(inDegree[node] == 0) {
                    q.offer(node);
                }
            }
        }

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            result.add(new ArrayList<>(ans.get(i)));
        }

        return result;
    }
}

/*
In Java, TreeSet is implemented using a Red-Black Tree (self-balancing BST).

Therefore, most operations take \(O(\log N)\) time.
TreeSet Time Complexities
Operation	Time Complexity
add(x)	\(O(\log N)\)
remove(x)	\(O(\log N)\)
contains(x)	\(O(\log N)\)
first()	\(O(\log N)\)
last()	\(O(\log N)\)
size()	\(O(1)\)
isEmpty()	\(O(1)\)
Iteration through all elements	\(O(N)\)
addAll(collection)	\(O(M\log(N+M))\) generally
clear()	\(O(N)\)
*/
