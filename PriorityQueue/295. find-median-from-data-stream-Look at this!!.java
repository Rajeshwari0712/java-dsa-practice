/*
pq1 stores first half and pq2 stores second half the the difference between their sizes should be at most 1 and pq1.size()-pq2.size() <=1
*/

class MedianFinder {
    PriorityQueue<Integer> pq1;
    PriorityQueue<Integer> pq2;

    public MedianFinder() {
        pq1 = new PriorityQueue<>(Collections.reverseOrder());
        pq2 = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(pq1.isEmpty() || pq1.peek()>=num)
        pq1.offer(num);
        else  {
            pq2.offer(num);
        }
        if(pq1.size() > pq2.size() + 1) {
            pq2.offer(pq1.poll());
        }
        else if(pq2.size() > pq1.size()) {
            pq1.offer(pq2.poll());
        }
    }
    
    public double findMedian() {
        if(pq1.size()==pq2.size()) {
            return ((double)pq1.peek()+(double)pq2.peek())/(double)2;
        }
        else
        return (double)pq1.peek();
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
