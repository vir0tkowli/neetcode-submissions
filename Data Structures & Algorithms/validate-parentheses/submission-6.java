class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        String closeBraces = "}]>)";
        Map<Character, Character> openToClose = new HashMap<>();
        openToClose.put('(', ')');
        openToClose.put('{', '}');
        openToClose.put('[', ']');
        openToClose.put('<', '>');

        for(char c : s.toCharArray()) {
            if(openToClose.containsKey(c)) {
                stack.push(c);
            } else if(closeBraces.contains(String.valueOf(c))) {
                if(!stack.isEmpty() && openToClose.get(stack.peek()) == c) {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
