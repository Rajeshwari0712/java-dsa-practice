class Solution {
    public int countSubarrays(int[] nums) {
        int ans = 0;
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++) {
            if(!set.isEmpty()) {
                if(set.contains(nums[i])) {
                    ans++;
                }
                else {
                    set.add(nums[i]);
                }
            }
            else {
                set.add(nums[i]);
            }
        }
        return ans;
    }
}
