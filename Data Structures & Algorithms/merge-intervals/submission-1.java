class Solution {
    public int[][] merge(int[][] intervals) {
        int[][] result = new int[intervals.length][2];
        Arrays.sort(intervals, Comparator.comparingInt(interval -> interval[0]));

        int i = 0;
        int resIdx = 0;
        while(i < intervals.length ) {
            int prevStart = intervals[i][0];
            int prevEnd = intervals[i][1];
            i++;
            while(i < intervals.length && prevEnd >= intervals[i][0]) {
                prevEnd = Math.max(prevEnd, intervals[i][1]);
                i++;
            }
            result[resIdx++] = new int[]{prevStart, prevEnd};
        }

        return Arrays.copyOf(result, resIdx);
    }
}
