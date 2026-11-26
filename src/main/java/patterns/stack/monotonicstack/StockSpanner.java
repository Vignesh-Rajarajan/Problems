package patterns.stack.monotonicstack;


import patterns.graphs.Pair;

import java.util.ArrayDeque;
import java.util.Deque;

class StockSpanner {

    Deque<Pair<Integer, Integer>> stack;

    public StockSpanner() {
        this.stack = new ArrayDeque<>();
    }

    public int next(int price) {
        int value = 1;
        while (!stack.isEmpty() && stack.peek().key() <= price) {
            value += stack.pop().value();
        }

        stack.push(new Pair<>(price, value));

        return stack.isEmpty() ? 0 : stack.peek().value();
    }
}