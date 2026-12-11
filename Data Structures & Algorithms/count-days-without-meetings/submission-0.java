class Solution {
    public int countDays(int days, int[][] meetings) {
        if (meetings.length == 0) {
            return days;
        }

        Arrays.sort(meetings, Comparator.comparingInt((int[] p) -> p[0]));

        int freeDays = meetings[0][0] -1;
        int i =0;
        while(i < meetings.length) {
            int[] prevMeeting = meetings[i];
            int end = prevMeeting[1];
            i++;
            while(i < meetings.length && end >= meetings[i][0]) {
                end = Math.max(end, meetings[i][1]);
                i++;

            }
            if (i < meetings.length) {
                freeDays += meetings[i][0] - end - 1;
            } else {
                freeDays += days - end;
            }
        }

        return freeDays;
    }
}
