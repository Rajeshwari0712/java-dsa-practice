class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        // code here
        int res[] = new int[n];
        Arrays.fill(res,0);
        for(int i=0;i<intervals.length;i++) {
            int l = intervals[i][0];
            int r = intervals[i][1];
            int val = intervals[i][2];
            res[r]+=val;
            if(l-1 >= 0) {
                res[l-1]+=-val;
            }
        }
        for(int i=res.length-2;i>=0;i--) {
            res[i]+=res[i+1];
        }
        return res;
    }
}
