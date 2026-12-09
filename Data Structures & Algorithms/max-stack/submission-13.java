class MaxStack {

    TreeSet<int[]> valueCount;
    TreeSet<int[]> countValue;
    int counter;

    public MaxStack() {
        Comparator<int[]> comparator = Comparator.comparingInt((int[] p) -> p[0]).thenComparingInt(p -> p[1]).reversed();
        valueCount = new TreeSet<>(comparator);
        countValue = new TreeSet<>(comparator);
    }
    
    public void push(int x) {
        countValue.add(new int[]{counter, x});
        //if(valueCount.size() == 0 || valueCount.first()[0] >= x) {
            valueCount.add(new int[]{x, counter});
        //}
        counter++;
    }
    
    public int pop() {
        int[] popped = countValue.pollFirst();
        //if(popped[1] >= valueCount.first()[0]) {
            valueCount.remove(new int[]{popped[1], popped[0]});
        //}
        return popped[1];
    }
    
    public int top() {
        return countValue.first()[1];
    }
    
    public int peekMax() {
        return valueCount.first()[0];
    }
    
    public int popMax() {
        int[] popped = valueCount.pollFirst();
        countValue.remove(new int[]{popped[1], popped[0]});
        return popped[0];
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
