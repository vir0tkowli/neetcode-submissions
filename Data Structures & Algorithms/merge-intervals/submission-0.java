class Solution {
    public int[][] merge(int[][] intervals) {
        int[][] result = new int[intervals.length][2];
        Arrays.sort(intervals, Comparator.comparingInt(interval -> interval[0]));

        int i = 0;
        int resIdx = 0;
        while(i < intervals.length ) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            i++;
            while(i < intervals.length && intervals[i][0] <= end) {
                end = Math.max(end, intervals[i][1]);
                i++;
            }
            result[resIdx++] = new int[]{start, end};
        }

        return Arrays.copyOf(result, resIdx);
    }
}
