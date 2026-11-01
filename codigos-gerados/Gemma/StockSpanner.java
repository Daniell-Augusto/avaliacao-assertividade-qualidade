import java.util.ArrayDeque;
import java.util.Deque;

class StockSpanner {

    private static class Element {
        int price;
        int span;

        Element(int price, int span) {
            this.price = price;
            this.span = span;
        }
    }

    private final Deque<Element> stack;

    public StockSpanner() {
        stack = new ArrayDeque<>();
    }

    public int next(int price) {
        int span = 1;
        while (!stack.isEmpty() && stack.peek().price <= price) {
            span += stack.pop().span;
        }
        stack.push(new Element(price, span));
        return span;
    }
}
