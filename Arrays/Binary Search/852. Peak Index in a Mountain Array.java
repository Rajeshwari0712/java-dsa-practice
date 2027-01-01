class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int l=0,h=arr.length-1;
        while(l<=h) {
            int m = l+(h-l)/2;
            if(m>0 && m<arr.length && arr[m]>arr[m-1] && arr[m]>arr[m+1])
            return m;
            if(m==0 || (arr[m]<arr[m+1] && arr[m]>arr[m-1]))
            l=m+1;
            else
            h=m-1;
        }
        return 0;
    }
}
