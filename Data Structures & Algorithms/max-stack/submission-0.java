class MaxStack {

    PriorityQueue<Pair<Integer, Integer>> countValue ;
    PriorityQueue<Pair<Integer, Integer>> valueCount;
    int counter = 0;

    public MaxStack() {
        Comparator<Pair<Integer, Integer>> byKeyThenValue =
    Comparator.comparingInt((Pair<Integer, Integer> p) -> p.getKey())
              .thenComparingInt(Pair::getValue).reversed();

        countValue = new PriorityQueue<>(byKeyThenValue);
        valueCount = new PriorityQueue<>(byKeyThenValue);
    }
    
    public void push(int x) {
        counter++;
        countValue.add(new Pair<>(counter, x));
        valueCount.add(new Pair<>(x, counter));
    }
    
    public int pop() {
        Pair<Integer, Integer> p = countValue.poll();
        valueCount.remove(new Pair<>(p.getValue(), p.getKey()));
        return p.getValue();
    }
    
    public int top() {
        return countValue.peek().getValue();
    }
    
    public int peekMax() {
        return valueCount.peek().getKey();

    }
    
    public int popMax() {
        Pair<Integer, Integer> p = valueCount.poll();
        countValue.remove(new Pair<>(p.getValue(), p.getKey()));
        return p.getKey();
    }
}

/**
 * Your MaxStack object will be instantiated and called as such:
 * MaxStack obj = new MaxStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.peekMax();
 * int param_5 = obj.popMax();
 */
