class Solution {
    public boolean possible(long m,int time[],int totalTrips) {
        long total = 0;
        for(int i=0;i<time.length;i++) {
            total += m/time[i];
        }
        if(total >= totalTrips)
        return true;
        return false;
    }
    public long minimumTime(int[] time, int totalTrips) {
        long l = 1;
        long h = Integer.MAX_VALUE;
        for(int i=0;i<time.length;i++) {
            if(time[i]<h)
            h = time[i];
        }
        h = h*totalTrips;
        long ans = -1;
        while(l<=h) {
            long m = l+(h-l)/2;
            if(possible(m,time,totalTrips)) {
                ans = m;
                h = m-1;
            }
            else {
                l = m+1;
            }
        }
        return ans;
    }
}
