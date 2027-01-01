class Solution {
    private boolean isPossible(int m,int bloomDay[],int k,int b) {
        int cn =0;
        int f=0;
        for(int i=0;i<bloomDay.length;i++) {
            if(bloomDay[i]<=m) {
                f++;
                if(f==k) {
                    cn++;
                    f=0;
                }
            }
            else
            f=0;
        }
        if(cn>=b)
        return true;
        return false;
    }
    public int minDays(int[] bloomDay, int b, int k) {
        if(k>bloomDay.length/b)
        return -1;
        int l = 1,h=0;
        for(int i=0;i<bloomDay.length;i++) {
            h = Math.max(h,bloomDay[i]);
        }
        int ans = -1;
        while(l<=h) {
            int m = l+(h-l)/2;
            if(isPossible(m,bloomDay,k,b)) {
                ans = m;
                h=m-1;
            }
            else
            l=m+1;
        }
        return ans;
    }
}
