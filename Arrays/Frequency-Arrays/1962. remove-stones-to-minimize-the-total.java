/*
here clearly observe the point that we have to round up the piles frequency for some integers rounding up results in the same number so clearly update the freq
*/


class Solution {
    public int minStoneSum(int[] piles, int k) {
        int freq[] = new int[10000+1];
        for(int i=0;i<piles.length;i++) {
            freq[piles[i]]++;
        }
        for(int i=freq.length-1;i>=0;i--) {
            if(freq[i]<=k) {
                int temp = freq[i];
                k-=temp;
                freq[(i+1)/2]+=temp;
                freq[i]-=temp;
            }
            else {
                freq[(i+1)/2]+=k;
                freq[i]-=k;
                break;
            }
        }
        int ans = 0;
        for(int i=0;i<freq.length;i++) {
            ans+=freq[i]*i;
        }
        return ans;
    }
}
