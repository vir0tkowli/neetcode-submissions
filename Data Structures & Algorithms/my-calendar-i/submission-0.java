class MyCalendar {
    TreeSet<int[]> intervals;

    public MyCalendar() {
        Comparator<int[]> comparator = Comparator.comparingInt((int[] i) -> i[0]);
        intervals = new TreeSet<>(comparator);
    }
    
    public boolean book(int startTime, int endTime) {
        int[] newInterval = new int[]{startTime, endTime};
        if(intervals.size() < 1) {
            intervals.add(newInterval);
            return true;
        }

        int[] previous = intervals.lower(newInterval);  // starts before startTime
        if (previous != null && previous[1] > startTime) {
            return false;
        }
        int[] next = intervals.ceiling(newInterval);    // starts at or after startTime
        if (next != null && next[0] < endTime) {
            return false;
        }

        
        intervals.add(newInterval);
        return true;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */