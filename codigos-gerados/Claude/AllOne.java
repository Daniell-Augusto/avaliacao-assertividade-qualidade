import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class AllOne {

    private static class Bucket {
        int count;
        Set<String> keys = new HashSet<>();
        Bucket prev;
        Bucket next;

        Bucket(int count) {
            this.count = count;
        }
    }

    private final Bucket head;
    private final Bucket tail;
    private final Map<String, Bucket> keyToBucket;

    public AllOne() {
        this.head = new Bucket(0);
        this.tail = new Bucket(Integer.MAX_VALUE);
        head.next = tail;
        tail.prev = head;
        this.keyToBucket = new HashMap<>();
    }

    public void inc(String key) {
        Bucket cur = keyToBucket.get(key);
        if (cur == null) {
            Bucket first = head.next;
            if (first.count != 1) {
                first = insertAfter(head, 1);
            }
            first.keys.add(key);
            keyToBucket.put(key, first);
            return;
        }
        Bucket nxt = cur.next;
        if (nxt.count != cur.count + 1) {
            nxt = insertAfter(cur, cur.count + 1);
        }
        nxt.keys.add(key);
        keyToBucket.put(key, nxt);
        cur.keys.remove(key);
        if (cur.keys.isEmpty()) {
            removeBucket(cur);
        }
    }

    public void dec(String key) {
        Bucket cur = keyToBucket.get(key);
        if (cur == null) {
            return;
        }
        if (cur.count == 1) {
            keyToBucket.remove(key);
        } else {
            Bucket prv = cur.prev;
            if (prv.count != cur.count - 1) {
                prv = insertAfter(prv, cur.count - 1);
            }
            prv.keys.add(key);
            keyToBucket.put(key, prv);
        }
        cur.keys.remove(key);
        if (cur.keys.isEmpty()) {
            removeBucket(cur);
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

    private Bucket insertAfter(Bucket node, int count) {
        Bucket b = new Bucket(count);
        b.prev = node;
        b.next = node.next;
        node.next.prev = b;
        node.next = b;
        return b;
    }

    private void removeBucket(Bucket b) {
        b.prev.next = b.next;
        b.next.prev = b.prev;
    }
}
