class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Pair<Integer, Character>> available = new PriorityQueue<>((a, b) -> Integer.compare(b.getKey(), a.getKey()));
         // (next available time, task): earliest time first
        PriorityQueue<Pair<Integer, Character>> processing = new PriorityQueue<>(Comparator.comparingInt(Pair::getKey));

        Map<Character, Integer> freqMap = new HashMap<>();
        for(char task : tasks) {
            freqMap.merge(task, 1, Integer::sum);
        }

        for(Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            available.offer(new Pair<>(entry.getValue(), entry.getKey()));
        }

        int time = 0;

        while(!available.isEmpty() || !processing.isEmpty()) {
            time++;

            if(available.isEmpty()) {
                time = Math.max(time, processing.peek().getKey());
            }
            
            // Move every task that can run now back to available.
            while(!processing.isEmpty() && time >= processing.peek().getKey()) {
                char nextTask = processing.poll().getValue();
                available.offer(new Pair<>(freqMap.get(nextTask), nextTask));
            }

            Pair<Integer, Character> next = available.poll();
            char task = next.getValue();
            int remaining = next.getKey() - 1;
            freqMap.put(task, remaining);

            if (remaining > 0) {
                processing.offer(new Pair<>(time + n + 1, task));
            }
        }

        return time;
    }
}
