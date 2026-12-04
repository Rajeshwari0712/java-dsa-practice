
// Leetcode 678

/**************************************************************************Approach 1 DP*******************************************************************************************/

class Solution {

    private Boolean[][] dp;

    private boolean helper(String s, int i, int open) {

        if (open < 0)
            return false;

        if (i == s.length())
            return open == 0;

        if (dp[i][open] != null)
            return dp[i][open];

        char ch = s.charAt(i);

        boolean ans;

        if (ch == '(') {

            ans = helper(s, i + 1, open + 1);

        } 
        else if (ch == ')') {

            ans = helper(s, i + 1, open - 1);

        } 
        else {

            ans =
                helper(s, i + 1, open + 1) ||
                helper(s, i + 1, open - 1) ||
                helper(s, i + 1, open);
        }

        return dp[i][open] = ans;
    }
  

    public boolean checkValidString(String s) {

        dp = new Boolean[s.length()][s.length() + 1];

        return helper(s, 0, 0);
    }

/********************************************************************************Approach2 *********************************************************************************/

public boolean checkValidString(String s) {
            
        int open = 0;
        int star = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == '(')
                open++;
            else if(ch == '*')
                star++;
            else {
                if(open > 0)
                    open--;
                else if(star > 0)
                    star--;
                else
                    return false;
            }
        }
        open = 0;
        star = 0;

        for(int i = s.length()-1; i >= 0; i--) {
            char ch = s.charAt(i);

            if(ch == ')')
                open++;
            else if(ch == '*')
                star++;
            else {
                if(open > 0)
                    open--;
                else if(star > 0)
                    star--;
                else
                    return false;
            }
        }

        return true;
    }
