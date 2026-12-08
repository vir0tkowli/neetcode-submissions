class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int count = 0;
        int idx = 0;

        Arrays.sort(intervals, Comparator.comparingInt(interval -> interval[0]));

        while(idx < intervals.length) {
            int start = intervals[idx][0];
            int end = intervals[idx][1];
            idx++;
            while(idx < intervals.length && intervals[idx][0] < end) {
                count++;
                end = Math.min(end, intervals[idx][1]);
                idx++;
            }
        }

        return count;
    }
}
