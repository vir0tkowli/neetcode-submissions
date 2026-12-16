/*
    popMax() -> O(n)
    everything else -> O(1)
*/
class MaxStack {
    Stack<Integer> stack;
    Stack<Integer> maxStack;
    
    public MaxStack() {
        stack = new Stack<>();
        maxStack = new Stack<>();
    }
    
    public void push(int x) {
        stack.push(x);
        if (maxStack.isEmpty() || x >= maxStack.peek()) {
            maxStack.push(x);
        }        
    }
    
    public int pop() {
        int popped = stack.pop();
        if(!maxStack.isEmpty() && popped >= maxStack.peek()) {
            maxStack.pop();
        }
        return popped;
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int peekMax() {
        return maxStack.peek();
    }
    
    public int popMax() {
        int max = maxStack.peek();
        Stack<Integer> buffer = new Stack<>();

        while (stack.peek() != max) {
            buffer.push(stack.pop());
        }

        //pop(); // Remove the top-most occurrence of max.
        stack.pop();
        maxStack.pop();

        while (!buffer.isEmpty()) {
            push(buffer.pop());
        }

        return max;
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
