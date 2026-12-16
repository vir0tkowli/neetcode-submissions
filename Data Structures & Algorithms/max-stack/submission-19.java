class MaxStack {
    /**
    9 -> 1 -> 2 -> 9
    stack (ordering)
    maxStack (maxOrdering)
    add to maxStack if val >= maxStack.peek()
    = because we want to keep track of duplicates.
    9 -> 1 -> 2 -> 9
    9 -> 9
    popMax()
    9 -> 1 -> 2 
    9

    popMax()
    9 -> 1 -> 2 buff: 2 -> 1 stk : 1 -> 2
    . maxStk: 1 -> 2

    2 orderedSets. One set to keep track of insertion order. The other to keep track of max values.
    countValue: 0,9 -> 1,1 -> 2,2 -> 3,9
    valueCount: 1,1 -> 2,2 -> 9,0 -> 9,3
    popMax()
    countValue: 0,9 -> 1,1 -> 2,2
    valueCount: 1,1 -> 2,2 -> 9,0
    pop()
    countValue: 0,9 -> 1,1
    valueCount: 1,1 -> 9,0
    popMax()
    countValue: 1,1
    valueCount: 1,1
    **/

    TreeSet<int[]> valueCount;
    TreeSet<int[]> countValue;
    int sequence;
    public MaxStack() {
        Comparator<int[]> comparator = Comparator.comparingInt((int[] p) -> p[0]).thenComparingInt(p -> p[1]).reversed();
        valueCount = new TreeSet<>(comparator);
        countValue = new TreeSet<>(comparator);
        sequence = 0;
    }

    public void push(int value) {
        valueCount.add(new int[]{value, sequence});
        countValue.add(new int[]{sequence++, value});

    }

    public int pop() {
        int[] popped = countValue.pollFirst();
        valueCount.remove(new int[]{popped[1], popped[0]});
        return popped[1];
    }

    public int top() {
        return countValue.first()[1];
    }

    public int popMax() {
        int[] popped = valueCount.pollFirst();
        countValue.remove(new int[]{popped[1], popped[0]});
        return popped[0];
    }
    public int peekMax() {
        return valueCount.first()[0];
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
