class Solution {
    public boolean isValid(String s) {
        String closed = ")}]>";
        Map<Character, Character> openToCloseMap = new HashMap<>();
        openToCloseMap.put('(', ')');
        openToCloseMap.put('[', ']');
        openToCloseMap.put('{', '}');
        openToCloseMap.put('<', '>');

        Stack<Character> stack = new Stack<>();
        for(char c : s.toCharArray()) {
            if(openToCloseMap.containsKey(c)) {
                stack.push(c);
            } else if(closed.contains(String.valueOf(c))) {
                if(!stack.isEmpty() && c == openToCloseMap.get(stack.peek())) {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
