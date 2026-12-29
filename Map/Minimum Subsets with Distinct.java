class Solution {
    public int minSubsets(int[] arr) {
        // code here
        int max = 0;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++) {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
            max = Math.max(max,map.get(arr[i]));
        }
        return max;
    }
}
