class Solution {
    public int longestEqualK(int[] arr, int k) {

        int i = 0, j = 0;
        long sum = 0;
        int ans = 0;

        Deque<Integer> q = new LinkedList<>();

        while(j < arr.length) {

            while(!q.isEmpty() && arr[q.peekLast()] <= arr[j]) {
                q.pollLast();
            }

            q.offerLast(j);
            sum += arr[j];

            while((long)(j-i+1)*arr[q.peekFirst()] - sum > k) {

                sum -= arr[i];

                if(q.peekFirst() == i)
                    q.pollFirst();

                i++;
            }

            ans = Math.max(ans, j-i+1);
            j++;
        }

        return ans;
    }
}
