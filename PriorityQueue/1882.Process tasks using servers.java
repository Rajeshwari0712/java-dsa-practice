
class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {

        int ans[] = new int[tasks.length];
        PriorityQueue<int[]> free = new PriorityQueue<>((a,b)-> {
            if(a[0]==b[0])
            return Integer.compare(a[1],b[1]);
            return Integer.compare(a[0],b[0]);
        });

        PriorityQueue<int[]> busy = new PriorityQueue<>((a,b)-> {
            if(a[0]==b[0]) {
                if(a[1]==b[1])
                return Integer.compare(a[2],b[2]);
                return Integer.compare(a[1],b[1]);
            }
            return Integer.compare(a[0],b[0]);
        });

        for(int i=0;i<servers.length;i++) {
            free.offer(new int[]{servers[i],i});
        }
        for(int i=0;i<tasks.length;i++) {
            while(busy.size()!=0 && busy.peek()[0]<=i) {
                int arr[] = busy.poll();
                free.offer(new int[]{arr[1],arr[2]});
            }
            if(free.size()==0) {
                int arr[] = busy.poll();
                ans[i] = arr[2];
                busy.offer(new int[]{arr[0]+tasks[i],arr[1],arr[2]});
            }
            else {
                int freeAval[] = free.poll();
                ans[i] = freeAval[1];
                busy.offer(new int[]{i+tasks[i],freeAval[0],freeAval[1]});
            }

        }
        return ans;
    }
}
