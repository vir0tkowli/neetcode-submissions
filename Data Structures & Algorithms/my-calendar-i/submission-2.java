class MyCalendar {

    TreeSet<int[]> calendar;

    public MyCalendar() {
        Comparator<int[]> comparator = Comparator.comparingInt((int[] p)-> p[0]);
        calendar = new TreeSet<>(comparator);
    }
    
    public boolean book(int startTime, int endTime) {
        int[] previous = calendar.lower(new int[]{startTime, endTime});
        if(previous != null && previous[1] > startTime) {
            return false;
        }
        int[] next = calendar.ceiling(new int[]{startTime, endTime});
        if(next != null && next[0] < endTime) {
            return false;
        }
        calendar.add(new int[]{startTime, endTime});
        return true;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */