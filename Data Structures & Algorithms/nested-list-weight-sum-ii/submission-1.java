/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     // Constructor initializes an empty nested list.
 *     public NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     public NestedInteger(int value);
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // Set this NestedInteger to hold a single integer.
 *     public void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     public void add(NestedInteger ni);
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return empty list if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */

class Solution {
    int maxDepth = 0;
    
    public int depthSumInverse(List<NestedInteger> nestedList) {
        findMaxDepth(1, nestedList);
        return dfs(1, nestedList);
    }

    private void findMaxDepth(int curDepth, List<NestedInteger> nestedList) {
        maxDepth = Math.max(maxDepth, curDepth);
        for(NestedInteger ni: nestedList) {
            if(ni.isInteger()) {
                continue;
            } else {
                findMaxDepth(curDepth + 1, ni.getList());
            }
        }
    }

    private int dfs(int curDepth, List<NestedInteger> nestedList) {
        int result = 0;
        for(NestedInteger ni: nestedList) {
            if(ni.isInteger()) {
                result += ni.getInteger() * (maxDepth - curDepth + 1);
            } else {
                result += dfs(curDepth + 1, ni.getList());
            }
        }
        return result;
    }
}
