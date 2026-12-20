/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, (a, b)-> Integer.compare(a.end, b.end));

        int count = 0, lastEnd = Integer.MIN_VALUE;

        for(Interval interval: intervals){
            if(interval.start >= lastEnd){
                count++;
                lastEnd = interval.end;
            }
        }

        return count == intervals.size();
    }
}
