class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        Comparator<int[]> comparator = Comparator.comparingInt((int[] p) -> p[0]);
        TreeSet<int[]> intervalsSet = new TreeSet<>(comparator);

        for(int[] interval : intervals) {
            intervalsSet.add(interval);
        }

        int start = newInterval[0]; int end = newInterval[1];
        int[] prev = intervalsSet.floor(newInterval);
        if (prev != null && prev[1] >= start) {
                start = prev[0];
                end = Math.max(end, prev[1]);
                intervalsSet.remove(prev);
        }
        int[] next = intervalsSet.ceiling(newInterval);

        while(next != null && end >= next[0]) {
            end = Math.max(end, next[1]);
            intervalsSet.remove(next);
            next = intervalsSet.ceiling(newInterval);
        }
        intervalsSet.add(new int[]{start, end});

        return intervalsSet.toArray(new int[0][]);

    }
}
