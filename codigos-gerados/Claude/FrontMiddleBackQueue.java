import java.util.ArrayDeque;
import java.util.Deque;

class FrontMiddleBackQueue {

    private final Deque<Integer> left;
    private final Deque<Integer> right;

    public FrontMiddleBackQueue() {
        this.left = new ArrayDeque<>();
        this.right = new ArrayDeque<>();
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
        if (left.size() < right.size()) {
            left.addLast(val);
        } else {
            right.addFirst(val);
        }
        balance();
    }

    public void pushBack(int val) {
        right.addLast(val);
        balance();
    }

    public int popFront() {
        if (left.isEmpty() && right.isEmpty()) {
            return -1;
        }
        int res = left.isEmpty() ? right.pollFirst() : left.pollFirst();
        balance();
        return res;
    }

    public int popMiddle() {
        if (left.isEmpty() && right.isEmpty()) {
            return -1;
        }
        int res;
        if (left.size() == right.size()) {
            res = left.pollLast();
        } else {
            res = right.pollFirst();
        }
        balance();
        return res;
    }

    public int popBack() {
        if (right.isEmpty()) {
            return -1;
        }
        int res = right.pollLast();
        balance();
        return res;
    }
}
