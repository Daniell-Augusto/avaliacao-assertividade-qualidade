import java.util.*;

class AllOne {

    private static class Node {
        int count;
        Set<String> keys;
        Node prev, next;

        Node(int count) {
            this.count = count;
            this.keys = new LinkedHashSet<>();
        }
    }

    private final Map<String, Node> keyCountMap;
    private final Node head;
    private final Node tail;

    public AllOne() {
        keyCountMap = new HashMap<>();
        head = new Node(0);
        tail = new Node(0);
        head.next = tail;
        tail.prev = head;
    }

    private void addNodeAfter(Node node, Node newNode) {
        newNode.prev = node;
        newNode.next = node.next;
        node.next.prev = newNode;
        node.next = newNode;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void inc(String key) {
        if (keyCountMap.containsKey(key)) {
            Node node = keyCountMap.get(key);
            int newCount = node.count + 1;
            node.keys.remove(key);
            if (node.keys.isEmpty()) {
                removeNode(node);
            }
            Node next = (node.keys.isEmpty()) ? node.prev : node;
            if (next.next != tail && next.next.count == newCount) {
                next.next.keys.add(key);
                keyCountMap.put(key, next.next);
            } else {
                Node newNode = new Node(newCount);
                addNodeAfter(next, newNode);
                newNode.keys.add(key);
                keyCountMap.put(key, newNode);
            }
        } else {
            if (head.next != tail && head.next.count == 1) {
                head.next.keys.add(key);
                keyCountMap.put(key, head.next);
            } else {
                Node newNode = new Node(1);
                addNodeAfter(head, newNode);
                newNode.keys.add(key);
                keyCountMap.put(key, newNode);
            }
        }
    }

    public void dec(String key) {
        Node node = keyCountMap.get(key);
        int newCount = node.count - 1;
        node.keys.remove(key);
        if (newCount == 0) {
            keyCountMap.remove(key);
            if (node.keys.isEmpty()) {
                removeNode(node);
            }
            return;
        }
        if (node.keys.isEmpty()) {
            Node prev = node.prev;
            removeNode(node);
            if (prev != head && prev.count == newCount) {
                prev.keys.add(key);
                keyCountMap.put(key, prev);
            } else {
                Node newNode = new Node(newCount);
                addNodeAfter(prev, newNode);
                newNode.keys.add(key);
                keyCountMap.put(key, newNode);
            }
        } else {
            if (node.prev != head && node.prev.count == newCount) {
                node.prev.keys.add(key);
                keyCountMap.put(key, node.prev);
            } else {
                Node newNode = new Node(newCount);
                addNodeAfter(node.prev, newNode);
                newNode.keys.add(key);
                keyCountMap.put(key, newNode);
            }
        }
    }

    public String getMaxKey() {
        if (head.next == tail) {
            return "";
        }
        return tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        if (head.next == tail) {
            return "";
        }
        return head.next.keys.iterator().next();
    }
}
