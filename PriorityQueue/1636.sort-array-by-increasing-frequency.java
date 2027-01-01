class Solution {
    public int[] frequencySort(int[] nums) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> {
            if(a[1]==b[1])
            return Integer.compare(b[0],a[0]);
            return Integer.compare(a[1],b[1]);
        });
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(int key : map.keySet()) {
            int a[] = new int[2];
            a[0]=key;
            a[1]=map.get(key);
            pq.offer(a);
        }

        int res[] = new int[nums.length];
        int i=0;
        while(!pq.isEmpty()) {
            int curr[] = pq.poll();
            int num = curr[0];
            int cn = curr[1];
            for(int j=0;j<cn;j++) {
                res[i++]=num;
            }
        }
        return res;
    }
}
