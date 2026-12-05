class Solution {
    public List<Integer> minAvailableDuration(int[][] slots1, int[][] slots2, int duration) {
        PriorityQueue<int[]> slots = new PriorityQueue<>((a,b) -> a[0] - b[0]);

        for (int[] slot : slots1) {
            if ((long) slot[1] - slot[0] >= duration) {
                slots.offer(slot);
            }
        }

        for (int[] slot : slots2) {
            if ((long) slot[1] - slot[0] >= duration) {
                slots.offer(slot);
            }
        }

        while(!slots.isEmpty()) {
            int[] first = slots.poll();
            int[] second = slots.peek();
            if(second == null) {
                return new ArrayList<>();
            }
            int start = second[0];
            int end = Math.min(first[1], second[1]);
            if (end - start >= duration) {
                return Arrays.asList(start, start + duration);
            }
        }
        return new ArrayList<>();
    }
}
