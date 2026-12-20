class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans = 0;
        int i=0;
        while(i<nums.length) {
            int j = i;
            long len = 0;
            while(j<nums.length && nums[i]==nums[j]) {
                len++;
                j++;
            }
            ans += len*(len+1)/2;
            i=j;
        }
        return ans;
    }
}
