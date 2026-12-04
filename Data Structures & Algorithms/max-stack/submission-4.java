/*
    pops() -> O(logn)
    peeks()-> O(logn)
    top() -> O(1)
*/
class MaxStack {
    TreeSet<Pair<Integer, Integer>> countValue; // (insertion ID, value)
    TreeSet<Pair<Integer, Integer>> valueCount; // (value, insertion ID)
    int counter = 0;

    public MaxStack() {
        Comparator<Pair<Integer, Integer>> byKeyThenValue =
            Comparator.comparingInt((Pair<Integer, Integer> p) -> p.getKey())
                      .thenComparingInt(Pair::getValue)
                      .reversed();

        countValue = new TreeSet<>(byKeyThenValue);
        valueCount = new TreeSet<>(byKeyThenValue);
    }

    public void push(int x) {
        countValue.add(new Pair<>(counter, x));
        valueCount.add(new Pair<>(x, counter));
        counter++;
    }

    public int pop() {
        Pair<Integer, Integer> p = countValue.pollFirst(); // (id, value)
        valueCount.remove(new Pair<>(p.getValue(), p.getKey()));
        return p.getValue();
    }

    public int top() {
        return countValue.first().getValue();
    }

    public int peekMax() {
        return valueCount.first().getKey();
    }

    public int popMax() {
        Pair<Integer, Integer> p = valueCount.pollFirst(); // (value, id)
        countValue.remove(new Pair<>(p.getValue(), p.getKey()));
        return p.getKey();
    }
}