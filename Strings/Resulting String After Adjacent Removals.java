//LEETCODE 3561

class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(!st.isEmpty()) {
                char top = st.peek();

                if(Math.abs(top - ch) == 1 || Math.abs(top - ch) == 25) {
                    st.pop();
                    continue;
                }
            }

            st.push(ch);
        }

        StringBuilder sb = new StringBuilder();

        while(!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}
