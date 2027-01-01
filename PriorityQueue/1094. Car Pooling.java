class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        Arrays.sort(trips,(a,b)->Integer.compare(a[1],b[1]));
        int total = 0;
        int end = -1;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> Integer.compare(a[0],b[0]));
        for(int i=0;i<trips.length;i++) {
            while(!pq.isEmpty() && pq.peek()[0]<=trips[i][1]) {
                total-=pq.peek()[1];
                pq.poll();
            }
            if(total+trips[i][0]<=capacity) {
                pq.offer(new int[]{trips[i][2],trips[i][0]});
                total+=trips[i][0];
            }
            else 
            return false;
        }
        return true;
    }
}
