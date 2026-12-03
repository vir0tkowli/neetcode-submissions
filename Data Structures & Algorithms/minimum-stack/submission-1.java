class MinStack {
    Stack<Integer> stack;
    Stack<Integer> minStack;

    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }
    
    public void push(int val) {
        if(minStack.isEmpty()) {
            minStack.push(val);
        } else if(!minStack.isEmpty() && val <= minStack.peek()) {
            minStack.push(val);
        }
        stack.push(val);
    }
    
    public void pop() {
        if(!minStack.isEmpty() && stack.peek() <= minStack.peek()) {
            minStack.pop();
        }
        if (!stack.isEmpty()) {
            stack.pop();
        } 
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minStack.isEmpty() ? -1 : minStack.peek();
    }
}
