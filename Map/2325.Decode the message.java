// Leetcode : 2325

class Solution {
    public String decodeMessage(String key, String message) {
        int ch[] = new int[26];
        Arrays.fill(ch,-1);
        int i=0;
        int cn = 0;
        while(i<key.length()) {
            char curr = key.charAt(i);
            if(curr==' ') {
                i++;
                continue;
            }
            int diff = key.charAt(i)-'a';
            if(ch[diff]==-1) {
                ch[diff] = cn;
                cn++;
            }
            i++;
        }
        StringBuilder sb = new StringBuilder();
        for(i=0;i<message.length();i++) {
            char curr = message.charAt(i);
            if(curr==' ') {
                sb.append(" ");
                continue;
            }
            int diff = message.charAt(i)-'a';
            sb.append((char)('a'+ch[diff]));
        }
        return sb.toString();
    }
}
