PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> Integer.compare(a[0],b[0]));
        for(int i=0;i<points.length;i++) {
            pq.offer(points[i]);
        }
        int cn=0;
        while(!pq.isEmpty()) {
            int curr[] = pq.poll();
            int min = curr[1];
            while(!pq.isEmpty() && pq.peek()[0]<=min) {
                min = Math.min(min,pq.poll()[1]);
            }
            cn++;
        }
        return cn;
