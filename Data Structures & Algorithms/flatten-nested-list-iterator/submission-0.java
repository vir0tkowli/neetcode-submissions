class NestedIterator {
    List<Integer> list;
    int pointer = 0;
    public NestedIterator(List<NestedInteger> nestedList) {
        list = new ArrayList<>();
        dfs(nestedList);
    }
    public Integer next() {
        return list.get(pointer++);
    }
    public boolean hasNext() {
        return pointer < list.size();
    }

    private void dfs(List<NestedInteger> nestedList) {
        List<Integer> result = new ArrayList<>();
        for(NestedInteger ni : nestedList) {
            if(ni.isInteger()) {
                list.add(ni.getInteger());
            } else {
                dfs(ni.getList());
            }
        }
    }
}
