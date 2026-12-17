/*
There might be several characters which will accept the current character to form a subsequence but we need to choose the one which has more length
bcz the next character depends only on the previous one
*/

class Solution {
    public int longestIdealString(String s, int k) {
        int dp[] = new int[26];
        int ans = Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++) {
            int diff = s.charAt(i)-'a';
            int max = 0;
            for(int j=0;j<26;j++) {
                if(Math.abs(diff-j)<=k) {
                    max = Math.max(dp[j],max);
                }
            }
            dp[diff] = 1+max;
            ans = Math.max(ans,dp[diff]);
        }
        return ans;
    }
}
