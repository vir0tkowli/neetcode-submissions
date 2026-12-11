class MyCalendar {
    TreeSet<int[]> myCalendar;

    public MyCalendar() {
        Comparator<int[]> comparator = Comparator.comparingInt((int[] i) -> i[0]);
        myCalendar = new TreeSet<>(comparator);
    }
    
    public boolean book(int startTime, int endTime) {
        int[] newInterval = new int[]{startTime, endTime};
    

        int[] previous = myCalendar.lower(newInterval);  // starts before startTime
        if (previous != null && previous[1] > startTime) {
            return false;
        }
        int[] next = myCalendar.ceiling(newInterval);    // starts at or after startTime
        if (next != null && next[0] < endTime) {
            return false;
        }

        
        myCalendar.add(newInterval);
        return true;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */