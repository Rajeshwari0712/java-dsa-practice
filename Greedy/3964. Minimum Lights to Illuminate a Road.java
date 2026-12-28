class Solution {
    public int minLights(int[] lights) {
        boolean vis[] = new boolean[lights.length];
        int curr=0;
        Arrays.fill(vis,false);
        for(int i=0;i<lights.length;i++) {
            if(lights[i]!=0) {
                curr=Math.max(curr-1,lights[i]);
                vis[i]=true;
            }
            else if(curr!=0) {
                vis[i]=true;
                curr--;
            }
        }
        curr=0;
        for(int i=lights.length-1;i>=0;i--) {
            if(lights[i]!=0) {
                curr=Math.max(curr-1,lights[i]);
                vis[i]=true;
            }
            else if(curr!=0) {
                vis[i]=true;
                curr--;
            }
        }

        int ans = 0;
        for(int i=0;i<lights.length;i++) {
            if(!vis[i]) {
                ans++;
                i+=2;
            }
        }
        return ans;
    }
}
