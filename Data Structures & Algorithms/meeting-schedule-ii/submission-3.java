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
    public int minMeetingRooms(List<Interval> intervals) {
        if(intervals.size()==1) return 1;

        //iterate through the times and find the latest meeting time.
        int latest = 0;
        for(Interval i : intervals){
            latest = Math.max(i.end,latest);
        }

        int[] changes = new int[latest+1];
        for(Interval i : intervals){
            changes[i.start]++;
            changes[i.end]--;
        }

        int rooms = 0; //this is the running counter of rooms in use
        int max = Integer.MIN_VALUE; 

        for(int x : changes){
            rooms+=x;
            max = Math.max(max,rooms);
        }
        return max;

    }
}
