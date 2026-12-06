class MaxStack {

    TreeSet<Pair<Integer, Integer>> valueCounter;
    TreeSet<Pair<Integer, Integer>> counterValue;

    int counter;
    public MaxStack() {
        Comparator<Pair<Integer, Integer>> comparator = Comparator.comparingInt((Pair<Integer, Integer> p) -> p.getKey()).thenComparingInt(Pair::getValue).reversed();
        valueCounter = new TreeSet<>(comparator);
        counterValue = new TreeSet<>(comparator);
        counter = 0;
    }

    public void push(int x) {
        valueCounter.add(new Pair<>(x, counter));
        counterValue.add(new Pair<>(counter, x));
        counter++;
    }

    public int top() {
        return counterValue.getFirst().getValue();
    }

    public int peekMax() {
        return valueCounter.getFirst().getKey();
    }

    public int pop() {
        Pair<Integer, Integer> p = counterValue.pollFirst();
        if (p.getValue() >= valueCounter.getFirst().getKey()) {
            valueCounter.remove(new Pair<>(p.getValue(), p.getKey()));
        }
        return p.getValue();
    }

    public int popMax() {
        Pair<Integer, Integer> p = valueCounter.pollFirst();
        counterValue.remove(new Pair<>(p.getValue(), p.getKey()));
        return p.getKey();
    }
}