import java.util.HashMap;
import java.util.Map;

class LFUCache {

    private static class Node {
        int key;
        int value;
        int freq;
        Node prev;
        Node next;

        Node(int key, int value, int freq) {
            this.key = key;
            this.value = value;
            this.freq = freq;
        }
    }

    private static class FreqList {
        Node head;
        Node tail;

        FreqList() {
            head = new Node(0, 0, 0);
            tail = new Node(0, 0, 0);
            head.next = tail;
            tail.prev = head;
        }

        boolean isEmpty() {
            return head.next == tail;
        }

        void addFirst(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }

        void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        Node removeLast() {
            Node last = tail.prev;
            remove(last);
            return last;
        }
    }

    private final int capacity;
    private int minFreq;
    private final Map<Integer, Node> keyMap;
    private final Map<Integer, FreqList> freqMap;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;
        this.keyMap = new HashMap<>();
        this.freqMap = new HashMap<>();
    }

    public int get(int key) {
        Node node = keyMap.get(key);
        if (node == null) {
            return -1;
        }
        touch(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (capacity <= 0) {
            return;
        }
        Node node = keyMap.get(key);
        if (node != null) {
            node.value = value;
            touch(node);
            return;
        }
        if (keyMap.size() >= capacity) {
            FreqList minList = freqMap.get(minFreq);
            Node evict = minList.removeLast();
            keyMap.remove(evict.key);
            if (minList.isEmpty()) {
                freqMap.remove(minFreq);
            }
        }
        Node newNode = new Node(key, value, 1);
        keyMap.put(key, newNode);
        freqMap.computeIfAbsent(1, k -> new FreqList()).addFirst(newNode);
        minFreq = 1;
    }

    private void touch(Node node) {
        FreqList oldList = freqMap.get(node.freq);
        oldList.remove(node);
        if (oldList.isEmpty()) {
            freqMap.remove(node.freq);
            if (node.freq == minFreq) {
                minFreq++;
            }
        }
        node.freq++;
        freqMap.computeIfAbsent(node.freq, k -> new FreqList()).addFirst(node);
    }
}
