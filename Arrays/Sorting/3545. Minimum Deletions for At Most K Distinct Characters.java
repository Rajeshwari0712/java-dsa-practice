class Solution {
    public int minDeletion(String s, int k) {
        int ch[] = new int[26];
        int dist = 0;
        for(int i=0;i<s.length();i++) {
            char c = s.charAt(i);
            ch[c-'a']++;
            if(ch[c-'a']==1)
            dist++;
        }
        if(dist<=k)
        return 0;
        Arrays.sort(ch);
        int ans = 0;
        dist-=k;
        for(int i=0;i<ch.length && dist>0;i++) {
            if(ch[i]!=0) {
                ans+=ch[i];
                dist--;
            }
        }
        return ans;
    }
}
