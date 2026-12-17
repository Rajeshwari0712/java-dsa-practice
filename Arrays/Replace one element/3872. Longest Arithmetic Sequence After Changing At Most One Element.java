
// Leetcode : 3872

class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int prefix[] = new int[n];
        int suffix[] = new int[n];

        // Build prefix array
        int d = nums[1] - nums[0];
        int cn = 2;

        prefix[0] = 1;
        prefix[1] = 2;

        for(int i = 2; i < n; i++) {

            if(nums[i] - nums[i-1] == d) {
                cn++;
            }
            else {
                cn = 2;
                d = nums[i] - nums[i-1];
            }

            prefix[i] = cn;
        }

        // Build suffix array
        d = nums[n-1] - nums[n-2];
        cn = 2;

        suffix[n-1] = 1;
        suffix[n-2] = 2;

        for(int i = n-3; i >= 0; i--) {

            if(nums[i+1] - nums[i] == d) {
                cn++;
            }
            else {
                cn = 2;
                d = nums[i+1] - nums[i];
            }

            suffix[i] = cn;
        }

        // Maximum without modification
        int ans = 2;

        for(int i = 0; i < n; i++) {
            ans = Math.max(ans, prefix[i]);
        }

        // Try replacing every element
        for(int i = 0; i < n; i++) {

            if(i == 0) {
                ans = Math.max(ans, suffix[i+1] + 1);
                continue;
            }

            if(i == n-1) {
                ans = Math.max(ans, prefix[i-1] + 1);
                continue;
            }

            int left = prefix[i-1];
            int right = suffix[i+1];

            // Extend only towards left or right
            ans = Math.max(ans, left + 1);
            ans = Math.max(ans, right + 1);

            int bridge = nums[i+1] - nums[i-1];

            // Join left and right
            if(left >= 2 && right >= 2) {

                int d1 = nums[i-1] - nums[i-2];
                int d2 = nums[i+2] - nums[i+1];

                if(d1 == d2 && bridge == 2 * d1) {
                    ans = Math.max(ans, left + right + 1);
                }
                else {

                    // Include one element from the opposite side
                    if(bridge == 2 * d1) {
                        ans = Math.max(ans, left + 2);
                    }

                    if(bridge == 2 * d2) {
                        ans = Math.max(ans, right + 2);
                    }
                }
            }

            // Only left has at least two elements
            else if(left >= 2) {

                int d1 = nums[i-1] - nums[i-2];

                if(bridge == 2 * d1) {
                    ans = Math.max(ans, left + 2);
                }
            }

            // Only right has at least two elements
            else if(right >= 2) {

                int d2 = nums[i+2] - nums[i+1];

                if(bridge == 2 * d2) {
                    ans = Math.max(ans, right + 2);
                }
            }

            // Both sides contain only one element
            else {
                ans = Math.max(ans, 3);
            }
        }

        return Math.min(ans, n);
    }
}
