/* 
The intuition for this problem is that we are trying to put one box in another box.
We try this for as many boxes as possible.
If no boxes fit we start a new box.
*/

class Solution {
    public int findMinArrowShots(int[][] points) {
        int n = points.length;
        Arrays.sort(points,(a,b)->Integer.compare(a[0],b[0]));
        int e = points[0][1];
        int cn = 1;
        for(int i=1;i<points.length;i++) {
            if(points[i][0]>e) {
                cn++;
                e = points[i][1];
            }
            else {
                e = Math.min(points[i][1],e);
            }
        }
        return cn;
    }
}
