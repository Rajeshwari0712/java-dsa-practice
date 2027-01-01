
// My Approach
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<nums.length;i++) {
            pq.offer(nums[i]);
        }
        int prev = Integer.MAX_VALUE;
        int cn = 0;
        for(int i=0;i<nums.length;i++) {
            int curr = pq.poll();
            System.out.println(curr);
                cn++;
                if(cn==k)
                return curr;
        }
        return 0;
    }
}

//Optimal approach

class Solution {

    public int findKthLargest(int[] nums, int k) {

        java.util.PriorityQueue<Integer> heap = new java.util.PriorityQueue<>();

        for (int x : nums) {

            heap.offer(x);

            if (heap.size() > k) heap.poll();

        }

        return heap.peek();

    }

