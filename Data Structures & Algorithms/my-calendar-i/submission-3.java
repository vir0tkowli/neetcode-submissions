class MyCalendar {
    private final TreeSet<int[]> calendar =
        new TreeSet<>(Comparator.comparingInt((int[] interval) -> interval[0]));

    public boolean book(int startTime, int endTime) {
        int[] request = {startTime, endTime};

        int[] previous = calendar.floor(request);
        if (previous != null && previous[1] > startTime) {
            return false;
        }

        int[] next = calendar.higher(request);
        if (next != null && next[0] < endTime) {
            return false;
        }

        return calendar.add(request);
    }
}