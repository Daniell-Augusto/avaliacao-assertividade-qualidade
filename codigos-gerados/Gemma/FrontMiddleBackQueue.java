import java.util.ArrayDeque;
import java.util.Deque;

class FrontMiddleBackQueue {

    private final Deque<Integer> left;
    private final Deque<Integer> right;

    public FrontMiddleBackQueue() {
        left = new ArrayDeque<>();
        right = new ArrayDeque<>();
    }

    private void balance() {
        while (left.size() > right.size()) {
            right.addFirst(left.pollLast());
        }
        while (right.size() > left.size() + 1) {
            left.addLast(right.pollFirst());
        }
    }

    public void pushFront(int val) {
        left.addFirst(val);
        balance();
    }

    public void pushMiddle(int val) {
        if (left.size() == right.size()) {
            right.addFirst(val);
        } else {
            left.addLast(val);
        }
        balance();
    }

    public void pushBack(int val) {
        right.addLast(val);
        balance();
    }

    public int popFront() {
        if (isEmpty()) {
            return -1;
        }
        int val;
        if (!left.isEmpty()) {
            val = left.pollFirst();
        } else {
            val = right.pollFirst();
        }
        balance();
        return val;
    }

    public int popMiddle() {
        if (isEmpty()) {
            return -1;
        }
        int val;
        if (left.size() == right.size()) {
            val = left.pollLast();
        } else {
            val = right.pollFirst();
        }
        balance();
        return val;
    }

    public int popBack() {
        if (isEmpty()) {
            return -1;
        }
        int val = right.pollLast();
        balance();
        return val;
    }

    private boolean isEmpty() {
        return left.isEmpty() && right.isEmpty();
    }
}
