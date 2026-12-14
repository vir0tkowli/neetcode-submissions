class Solution {
    public String minRemoveToMakeValid(String s) {
        int openCount = 0;
        int closeCount = 0;
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == ')') closeCount++;
        }

        for(char c : s.toCharArray()) {
            if(c =='(') {
                if(openCount == closeCount) {
                    continue;
                } else {
                   openCount++;
                }
                
            } else if(c == ')') {
                closeCount--;
                if(openCount == 0) {
                    continue;
                } else {
                    openCount--;
                }
            }
            sb.append(String.valueOf(c));
            
        }
        return sb.toString();
    }
}