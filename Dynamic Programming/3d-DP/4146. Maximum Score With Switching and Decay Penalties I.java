
class Solution {
    private long helper(int i,int prev,int k,int events[][],int transitionCost[][],int decay[],long dp[][][]) {
        if(i>=events.length)
        return 0;
        if(dp[i][prev][k]!=Long.MIN_VALUE)
        return dp[i][prev][k];
        long s1=0,s2=0,s3=0;
        int cur = prev;
        s1 = (long)events[i][cur]-(long)decay[cur]*k+helper(i+1,cur,k+1,events,transitionCost,decay,dp);
        cur+=1;
        cur%=3;
        s2 = (long)events[i][cur]-(long)transitionCost[prev][cur]+helper(i+1,cur,1,events,transitionCost,decay,dp);
        cur+=1;
        cur%=3;
        s3 = (long)events[i][cur]-(long)transitionCost[prev][cur]+helper(i+1,cur,1,events,transitionCost,decay,dp);
        return dp[i][prev][k] = Math.max(s1,Math.max(s2,s3));
    }
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        long ans = Long.MIN_VALUE;

        for(int s=0;s<3;s++) {
            long dp[][][] = new long[events.length][3][events.length];
            for(long m[][] : dp) {
                for(long n[] : m)
                    Arrays.fill(n,Long.MIN_VALUE);
            }
            ans = Math.max(ans,events[0][s]+helper(1,s,1,events,transitionCost,decay,dp));
        }
        return ans;
    }
}
