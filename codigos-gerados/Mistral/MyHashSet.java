class MyHashSet {

    private static final int SIZE = 1024;

    private static class Node {
        int key;
        Node next;

        Node(int key) {
            this.key = key;
        }
    }

    private final Node[] buckets;

    public MyHashSet() {
        buckets = new Node[SIZE];
    }

    public void add(int key) {
        int index = hash(key);
        Node current = buckets[index];
        while (current != null) {
            if (current.key == key) {
                return;
            }
            current = current.next;
        }
        Node node = new Node(key);
        node.next = buckets[index];
        buckets[index] = node;
    }

    public void remove(int key) {
        int index = hash(key);
        Node current = buckets[index];
        Node prev = null;
        while (current != null) {
            if (current.key == key) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    public boolean contains(int key) {
        Node current = buckets[hash(key)];
        while (current != null) {
            if (current.key == key) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    private int hash(int key) {
        return key % SIZE;
    }
}
