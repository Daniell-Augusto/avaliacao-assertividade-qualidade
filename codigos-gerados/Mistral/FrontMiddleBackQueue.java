class FrontMiddleBackQueue {

    private static class Node {
        int val;
        Node prev;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    private final Node head;
    private final Node tail;
    private int size;

    public FrontMiddleBackQueue() {
        head = new Node(0);
        tail = new Node(0);
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    public void pushFront(int val) {
        Node node = new Node(val);
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
        size++;
    }

    public void pushMiddle(int val) {
        Node prev = nodeAt(size / 2);
        Node node = new Node(val);
        node.next = prev.next;
        node.prev = prev;
        prev.next.prev = node;
        prev.next = node;
        size++;
    }

    public void pushBack(int val) {
        Node prev = tail.prev;
        Node node = new Node(val);
        node.next = tail;
        node.prev = prev;
        prev.next = node;
        tail.prev = node;
        size++;
    }

    public int popFront() {
        if (size == 0) {
            return -1;
        }
        Node node = head.next;
        remove(node);
        return node.val;
    }

    public int popMiddle() {
        if (size == 0) {
            return -1;
        }
        Node node = nodeAt((size - 1) / 2).next;
        remove(node);
        return node.val;
    }

    public int popBack() {
        if (size == 0) {
            return -1;
        }
        Node node = tail.prev;
        remove(node);
        return node.val;
    }

    private Node nodeAt(int index) {
        Node current;
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size; i > index; i--) {
                current = current.prev;
            }
        }
        return current;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
    }
}
