//Leetcode 1541

class Solution {
    public int minInsertions(String s) {
        int open = 0;
        int ans =0;
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i)=='(')
            open++;
            else {
                int cn = 1;
                if((i+1)<s.length() && s.charAt(i+1)==')') {
                    cn++;
                }
                if(cn!=2) 
                ans++;
                if(open>0)
                open--;
                else 
                ans++;
                if(cn==2)
                i++;
            }
        }
        if(open>0) {
            ans += open*2;
        }
        return ans;
    }
}
