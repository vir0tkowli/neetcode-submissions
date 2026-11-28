class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int num : nums) {
            freqMap.merge(num, 1, Integer::sum);
        }

        PriorityQueue<Pair<Integer, Integer>> heap = new PriorityQueue<>(
            Comparator.<Pair<Integer, Integer>>comparingInt(Pair::getKey));          

       for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            heap.offer(new Pair(entry.getValue(), entry.getKey()));

            if(heap.size() > k) {
                heap.poll();
            }
       }

       int idx = 0;
       int[] res = new int[k];
       while(!heap.isEmpty()) {
            res[idx++] = heap.poll().getValue();
       }

       return res;
    }
}
