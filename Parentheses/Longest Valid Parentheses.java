
/*************************************************************************LEETCODE 32 *********************************************************************************************/


class Solution {
    public int longestValidParentheses(String s) {
        boolean arr[] = new boolean[s.length()];
        Arrays.fill(arr,false);
        if(s.length()==0)
        return 0;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i)==')') {
                if(!st.isEmpty()) {
                    arr[st.pop()] = true;
                    arr[i]=true;
                }
            }
            else {
                st.push(i);
            }
        }
        int len =0;
        int ans = 0;
        for(int i=0;i<s.length();i++) {
            if(arr[i])
            len++;
            else
            len=0;
            
            ans = Math.max(ans,len);
        }
        return ans;
    }
}

// ******************************************************************************Optimized version*****************************************************************************// 

class Solution {
    public int longestValidParentheses(String s) {
        int n=s.length();
        if(n==0){
            return 0;
        }
        int open=0;
        int close=0;
        int result=0;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='('){
                open++;
            }else{
                close++;
            }
            if(open==close){
                result=Math.max(result,open+close);
            }else if(close>open){
                open=close=0;
            }
        }
        open=0;
        close=0;
        for(int i=n-1;i>=0;i--){
             char ch=s.charAt(i);
            if(ch=='('){
                open++;
            }else{
                close++;
            }
            if(open==close){
                result=Math.max(result,open+close);
            }else if(open>close){
                open=close=0;
            }
        }
        return result;
        
    }
}

/****************************************************************************************************************************************************************************/
//here i tried to check if each open brack and closed bracket is valid or not if a bracket is not valid i would set the count to zero and start a new sub string search.
