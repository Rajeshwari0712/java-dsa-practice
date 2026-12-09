//leetcode : 2256

class Solution {
    public int minimumAverageDifference(int[] nums) {
        long psum[] = new long[nums.length];
        psum[0] = nums[0];
        for(int i=1;i<nums.length;i++) {
            psum[i]+=psum[i-1]+nums[i];
        }
        long min = Long.MAX_VALUE;
        int idx=0;
        long val=0;
        for(int i=0;i<nums.length;i++) {
            if(i==nums.length-1)
            val = psum[nums.length-1]/nums.length;
            else
            val = Math.abs(psum[i]/(i+1)-(psum[nums.length-1]-psum[i])/(nums.length-i-1));
            if(min>val) {
                min = val;
                idx = i;
            }
        }
        return idx;
    }
}
/*
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long total = 0;

        for(int num : nums)
            total += num;

        long leftSum = 0;
        long min = Long.MAX_VALUE;
        int idx = 0;

        for(int i = 0; i < nums.length; i++) {

            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;

            if(i != nums.length - 1) {
                long rightSum = total - leftSum;
                rightAvg = rightSum / (nums.length - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < min) {
                min = diff;
                idx = i;
            }
        }

        return idx;
    }
} */
