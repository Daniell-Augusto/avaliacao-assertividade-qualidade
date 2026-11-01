class MyHashSet {

    private static class Node {
        int key;
        Node next;

        Node(int key) {
            this.key = key;
        }
    }

    private static final int SIZE = 10007;
    private final Node[] buckets;

    public MyHashSet() {
        this.buckets = new Node[SIZE];
    }

    private int hash(int key) {
        return key % SIZE;
    }

    public void add(int key) {
        int idx = hash(key);
        Node cur = buckets[idx];
        while (cur != null) {
            if (cur.key == key) {
                return;
            }
            cur = cur.next;
        }
        Node node = new Node(key);
        node.next = buckets[idx];
        buckets[idx] = node;
    }

    public void remove(int key) {
        int idx = hash(key);
        Node cur = buckets[idx];
        Node prev = null;
        while (cur != null) {
            if (cur.key == key) {
                if (prev == null) {
                    buckets[idx] = cur.next;
                } else {
                    prev.next = cur.next;
                }
                return;
            }
            prev = cur;
            cur = cur.next;
        }
    }

    public boolean contains(int key) {
        Node cur = buckets[hash(key)];
        while (cur != null) {
            if (cur.key == key) {
                return true;
            }
            cur = cur.next;
        }
        return false;
    }
}
