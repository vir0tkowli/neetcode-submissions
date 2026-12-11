class MaxStack {

    TreeSet<int[]> valueCount;
    TreeSet<int[]> countValue;
    Integer curMax;
    Integer curVal;
    int counter; //global counter

    /*
    top: 2->1->9    3,2 -> 2,1 -> 0,9
    top: 9->2->1    9,0 -> 2,3 -> 1,2

    if pop()
    1->9            2,1 -> 0,9
    9->1            9,0 -> 1,2
    if popMax()
    1               
    1

    0,5
    5,0
    push(1)
    1,1 -> 0,5
    5,0 -> 1,1
    push(5)
    2,5 -> 1,1 -> 0,5
    5,2 -> 5,0 -> 1,1
    */
    public MaxStack() {
        Comparator<int[]> comparator = Comparator.comparingInt((int[] p) -> p[0]).thenComparingInt(p -> p[1]).reversed();
        valueCount = new TreeSet<>(comparator);
        countValue = new TreeSet<>(comparator);
        counter = 0;
    }
    
    public void push(int x) {  
        valueCount.add(new int[]{x, counter});
        countValue.add(new int[]{counter++, x});
        updateVals();
    }
    
    public int pop() {
        int[] popped = countValue.pollFirst();    
        valueCount.remove(new int[]{popped[1], popped[0]});
        updateVals();
        return popped[1];
    }
    
    public int top() {
        if (curVal == null) throw new NoSuchElementException();
        return curVal;
    }
    
    public int peekMax() {
        if (curMax == null) throw new NoSuchElementException();
        return curMax;
    }
    
    public int popMax() {
        int[] popped = valueCount.pollFirst();
        countValue.remove(new int[]{popped[1], popped[0]});
        updateVals();
        return popped[0];
    }

    private void updateVals() {
        curMax = valueCount.isEmpty() ? null : valueCount.first()[0];
        curVal = countValue.isEmpty() ? null : countValue.first()[1];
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
