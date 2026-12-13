class Solution {
    public int minAddToMakeValid(String s) {
        int unmatchedOpen = 0;
        int missingOpen = 0;
        for (char c: s.toCharArray()) {
            if (c == '(') {
                unmatchedOpen++;
            } else if (unmatchedOpen > 0) {
                unmatchedOpen--;  // Match this ')' with an earlier '('.
            } else {
                missingOpen++;    // This ')' needs a '(' inserted before it.
            }
        }
        return missingOpen + unmatchedOpen;
    }
}
