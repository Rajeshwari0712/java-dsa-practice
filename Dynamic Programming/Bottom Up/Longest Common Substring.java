/*
0 ≤ s1.size(), s2.size() ≤ 5 * 103
s1 consists only of English alphabets
s2 consists only of English alphabets

here the main intuition is that we go character by character for one string and then we compare it with every character of other string
if the characters match we check if the previous character matched and update the the length based on that.
In other words it calculates the matched substrings till a particular length.
*/




class Solution {
    public int longCommSubstr(String s1, String s2) {
        // code here
        int ans = 0;
        int dp[][] = new int[s1.length()+1][s2.length()+1];
        for(int i=1;i<dp.length;i++) {
            for(int j=1;j<dp[i].length;j++) {
                if(s1.charAt(i-1)==s2.charAt(j-1)) {
                    dp[i][j]=1+dp[i-1][j-1];
                    ans = Math.max(ans,dp[i][j]);
                }
            }
        }
        return ans;
    }
}
