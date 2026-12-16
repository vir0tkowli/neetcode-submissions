class MaxStack {

    Stack<Integer> stack;
    Integer maxVal = null;
    public MaxStack() {
        stack = new Stack<>();
    }
    
    public void push(int x) {
        stack.push(x);
        if(maxVal == null || x > maxVal) {
            maxVal = x;
        }
    }
    
    public int pop() {
        int popped = stack.pop();
        if(maxVal == popped) {
            maxVal = stack.isEmpty() ? null : stack.peek();
            Stack<Integer> buffer = new Stack<>();
            while(!stack.isEmpty()) {
                int x = stack.pop();
                maxVal = Math.max(maxVal, x);
                buffer.push(x);
            }
            while(!buffer.isEmpty()) {
                stack.push(buffer.pop());
            }
        }
        return popped;
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int peekMax() {
        return maxVal;
    }
    
    public int popMax() {
        int removedMax = maxVal;
        Stack<Integer> buffer = new Stack<>();
        while(!stack.isEmpty() && removedMax != stack.peek()) {    
            buffer.push(stack.pop());
        }
        pop();
        while(!buffer.isEmpty()) {
            push(buffer.pop());
        }
        
        return removedMax;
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
