import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class AllOne {
    private static class Node {
        int freq;
        Set<String> keys;
        Node prev, next;

        Node(int freq) {
            this.freq = freq;
            this.keys = new HashSet<>();
        }
    }

    private Map<String, Node> keyToNode;
    private Node head, tail;

    public AllOne() {
        keyToNode = new HashMap<>();
        head = new Node(0);
        tail = new Node(0);
        head.next = tail;
        tail.prev = head;
    }

    private Node addNodeAfter(Node node, int freq) {
        Node newNode = new Node(freq);
        Node nextNode = node.next;
        node.next = newNode;
        newNode.prev = node;
        newNode.next = nextNode;
        nextNode.prev = newNode;
        return newNode;
    }

    private Node addNodeBefore(Node node, int freq) {
        Node newNode = new Node(freq);
        Node prevNode = node.prev;
        prevNode.next = newNode;
        newNode.prev = prevNode;
        newNode.next = node;
        node.prev = newNode;
        return newNode;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void inc(String key) {
        if (keyToNode.containsKey(key)) {
            Node currNode = keyToNode.get(key);
            int freq = currNode.freq;
            currNode.keys.remove(key);
            
            Node nextNode;
            if (currNode.next == tail || currNode.next.freq != freq + 1) {
                nextNode = addNodeAfter(currNode, freq + 1);
            } else {
                nextNode = currNode.next;
            }
            
            nextNode.keys.add(key);
            keyToNode.put(key, nextNode);
            
            if (currNode.keys.isEmpty()) {
                removeNode(currNode);
            }
        } else {
            Node firstNode = head.next;
            Node targetNode;
            if (firstNode == tail || firstNode.freq != 1) {
                targetNode = addNodeBefore(firstNode, 1);
            } else {
                targetNode = firstNode;
            }
            targetNode.keys.add(key);
            keyToNode.put(key, targetNode);
        }
    }

    public void dec(String key) {
        Node currNode = keyToNode.get(key);
        int freq = currNode.freq;
        currNode.keys.remove(key);
        
        if (freq == 1) {
            keyToNode.remove(key);
        } else {
            Node prevNode;
            if (currNode.prev == head || currNode.prev.freq != freq - 1) {
                prevNode = addNodeBefore(currNode, freq - 1);
            } else {
                prevNode = currNode.prev;
            }
            prevNode.keys.add(key);
            keyToNode.put(key, prevNode);
        }
        
        if (currNode.keys.isEmpty()) {
            removeNode(currNode);
        }
    }

    public String getMaxKey() {
        if (tail.prev == head) {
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
