//LEETCODE 856
/*
Carefully observe how we pop everytime when we encounter a closed bracket. 
Here the idea is that if we encounter open and closed braces which are side by side then we have to calculate score that is contributed by previous open brackets for this 
closed brace . And if the closed and open brace are not side by side we have calculated the score already so just continue.
*/
class Solution {
    public int scoreOfParentheses(String s) {
        int open =0;
        int ans = 0;
        boolean flag = false;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i)=='(') {
            st.push(i);
            }
            else {
                if((i-st.pop())!=1)
                continue;
                else {
                    if(st.size()==0)
                    ans++;
                    else
                    ans+= Math.pow(2,st.size());
                }
                

            }
            
        }
        return ans;
    }
}
