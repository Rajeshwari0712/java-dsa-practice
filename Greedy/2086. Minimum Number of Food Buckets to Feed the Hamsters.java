// Leetcode : 2086
/*
Here the greedy approach is that when we place the bucket on the right it might benifit the adjacent hamsters .
if it is not possible to place the bucket on the right try left.
*/


class Solution {
    public int minimumBuckets(String hamsters) {
        char arr[] = hamsters.toCharArray();
        int cn =0;
        if(arr.length==1) {
            if(arr[0]=='H')
            return -1;
        }
        for(int i=0;i<hamsters.length();i++) {
            if(arr[i]=='H') {
                if(i==0) {
                    if(arr[i+1]=='H')
                    return -1;
                    arr[i+1]='B';
                    cn++;
                }
            else if(i==arr.length-1) {
                  if(arr[i-1]=='H')
                  return -1;
                  if(arr[i-1]=='.')
                  cn++;  
            }
            else {
                if(arr[i-1]=='H' && arr[i+1]=='H')
                return -1;
                else if(arr[i-1]=='B')
                continue;
                else if(arr[i+1]=='.') {
                arr[i+1]='B';
                cn++;
                }
                else {
                    arr[i-1]='B';
                    cn++;
                }
                
            }
          }
        }
        return cn;
    }
}
