class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = tasks.length;
        // endingTime, serverId
        PriorityQueue<int[]> processing = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        // weight, serverIds
        PriorityQueue<Integer> available = new PriorityQueue<>(Comparator.comparingInt((Integer id) -> servers[id]).thenComparingInt(id -> id));
        for (int id = 0; id < servers.length; id++) {
            available.offer(id);
        }

        int[] result = new int[n];
        int time = 0;
        int resIdx = 0;

        for(int i = 0; i < n; i++) {
            time = Math.max(time, i);

            if (available.isEmpty()) {
                time = Math.max(time, processing.peek()[0]);
            }
            // Release every server that is free by this time.
            while(!processing.isEmpty() && processing.peek()[0] <= time) {
                int serverId = processing.poll()[1];
                available.offer(serverId);
                //result[resIdx++] = serverId;
            }

            int serverId = available.poll();
            result[resIdx++] = serverId;
            processing.offer(new int[]{time + tasks[i], serverId});
        }

        return result;
    }
}
