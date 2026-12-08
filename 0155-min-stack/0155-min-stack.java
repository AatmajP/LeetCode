class MinStack {
    private Deque<Integer> de;
    private Deque<Integer> min;

    public MinStack() {
        de = new ArrayDeque<>();
        min = new ArrayDeque<>();
    }

    public void push(int value) {
        de.push(value);
        if (min.isEmpty() || value <= min.peek()) {
            min.push(value);
        }
    }

    public void pop() {
        int t = de.pop();
        if (!min.isEmpty() && t == min.peek()) {
            min.pop();
        }
    }

    public int top() {
        return de.peek();
    }

    public int getMin() {
        return min.peek();
    }
}