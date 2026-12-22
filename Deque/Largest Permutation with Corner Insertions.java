class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        // code here
        Deque<Integer> dq = new LinkedList<>();
        dq.addFirst(arr[0]);
        for(int i=1;i<arr.length;i++) {
            if(arr[i]>=dq.peekFirst()) {
                dq.addFirst(arr[i]);
            }
            else {
                dq.addLast(arr[i]);
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        while(!dq.isEmpty()) {
            ans.add(dq.pollFirst());
        }
        return ans;
    }
}
