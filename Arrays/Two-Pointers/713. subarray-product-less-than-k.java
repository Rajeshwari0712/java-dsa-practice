class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int i=0,j=0;
        long prod = 1L;
        int cn=0;
        if(k==0)
        return 0;
        while(j<nums.length) {
            prod=prod*nums[j];
            while(prod>=k && i<j) {
                prod/=nums[i];
                i++;
            }
           // System.out.println(j-i+1);
            if(prod>=k) {
                j++;
            continue;
            }
            cn+=j-i+1;
            j++;
        }
        return cn;
    }
}
