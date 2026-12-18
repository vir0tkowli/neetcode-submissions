class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt((int[] i) -> i[0]));

        int[][] result = new int[intervals.length][2];
        int resIdx = 0;
        int start = 0;
        while(start < intervals.length) {
            int[] prevInt = intervals[start];
            int intStart = prevInt[0]; int intEnd = prevInt[1];
            start++;
            while(start < intervals.length && intervals[start][0] <= intEnd) {
                intStart = Math.min(intStart, intervals[start][0]);
                intEnd = Math.max(intEnd, intervals[start][1]);
                start++;
            }
            result[resIdx++] = new int[]{intStart, intEnd};
        }
        return Arrays.copyOf(result, resIdx);
    }
}
