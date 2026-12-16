class MaxStack {
    /**
    **/
    TreeSet<int[]> valueCount;
    TreeSet<int[]> countValue;
    int sequence;
    Integer maxVal;
    Integer curVal;
    public MaxStack() {
        Comparator<int[]> comparator = Comparator.comparingInt((int[] p) -> p[0]).thenComparingInt(p -> p[1]).reversed();
        valueCount = new TreeSet<>(comparator);
        countValue = new TreeSet<>(comparator);
        sequence = 0;
    }

    public void push(int value) {
        valueCount.add(new int[]{value, sequence});
        countValue.add(new int[]{sequence++, value});
        curVal = value;
        maxVal = maxVal == null ? value : Math.max(maxVal, value);
    }

    public int pop() {
        int[] popped = countValue.pollFirst();
        valueCount.remove(new int[]{popped[1], popped[0]});
        //update Cache
        updateValues();
        return popped[1];
    }

    public int top() {
        return curVal;
    }

    public int popMax() {
        int[] popped = valueCount.pollFirst();
        countValue.remove(new int[]{popped[1], popped[0]});
        updateValues();
        return popped[0];
    }
    public int peekMax() {
        return maxVal;
    }

    private void updateValues() {
        curVal = countValue.isEmpty() ? null : countValue.first()[1];
        maxVal = valueCount.isEmpty() ? null : valueCount.first()[0];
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
