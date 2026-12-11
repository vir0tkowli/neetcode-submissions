class MyCalendarTwo {
    TreeSet<int[]> doubleBookings;
    List<int[]> myCalander;
    public MyCalendarTwo() {
        myCalander = new ArrayList<>();
        Comparator<int[]> comp = Comparator.comparingInt((int[] p) -> p[0]);
        doubleBookings = new TreeSet<>(comp);
    }
    
    public boolean book(int startTime, int endTime) {
        int[] newInterval = new int[]{startTime, endTime};

        int[] prev = doubleBookings.lower(newInterval);
    
        if(prev != null && prev[1] > startTime) {
            return false;
        }
        int[] next = doubleBookings.ceiling(newInterval);
        if(next != null && next[0] < endTime ) {
            return false;
        }

        for (int[] event : myCalander) {
            int start = Math.max(startTime, event[0]);
            int end = Math.min(endTime, event[1]);

            if (start < end) {
                doubleBookings.add(new int[]{start, end});
            }
        }
        myCalander.add(newInterval);
        return true;
    }
}

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * MyCalendarTwo obj = new MyCalendarTwo();
 * boolean param_1 = obj.book(startTime,endTime);
 */