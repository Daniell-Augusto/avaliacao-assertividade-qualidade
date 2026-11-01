class MyHashSet {

    private static class Node {
        int key;
        Node next;

        Node(int key) {
            this.key = key;
        }
    }

    private static final int BUCKETS = 769;
    private final Node[] table;

    public MyHashSet() {
        table = new Node[BUCKETS];
    }

    private int hash(int key) {
        return key % BUCKETS;
    }

    public void add(int key) {
        int index = hash(key);
        Node current = table[index];
        while (current != null) {
            if (current.key == key) {
                return;
            }
            current = current.next;
        }
        Node newNode = new Node(key);
        newNode.next = table[index];
        table[index] = newNode;
    }

    public void remove(int key) {
        int index = hash(key);
        Node current = table[index];
        Node prev = null;
        while (current != null) {
            if (current.key == key) {
                if (prev == null) {
                    table[index] = current.next;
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
        int index = hash(key);
        Node current = table[index];
        while (current != null) {
            if (current.key == key) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
