class Solution {
    int x[];
    int y[];
    Solution() {
        x = new int[]{-1,0,0,1};
        y = new int[]{0,-1,1,0};
    }
    private boolean helper(int i,int j,int idx,String s,char[][] board,boolean vis[][]) {
        if(idx>=s.length())
        return true;
        if(i<0 || i>=board.length || j<0 || j>=board[0].length || vis[i][j])
        return false;
        if(s.charAt(idx)==board[i][j] ) {
            vis[i][j]=true;
            for(int k=0;k<4;k++) {
                if(helper(i+x[k],j+y[k],idx+1,s,board,vis))
                return true;
            }
            vis[i][j]=false;
        }
        return false;

    }
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++) {
            for(int j=0;j<board[i].length;j++) {
                boolean vis[][] = new boolean[board.length][board[i].length]; 
                if(helper(i,j,0,word,board,vis))
                    return true;
            }
        }
        return false;
    }
}
