class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b)->{
            if(a[1] == (b[1])) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[1], b[1]);
        });

        int count = 0, lastEnd = Integer.MIN_VALUE;
        
        for(int[]curr : intervals){
            if(curr[0] >= lastEnd){
                count++;
                lastEnd = curr[1];
            }
        }
        
        return intervals.length - count;
    }
}
