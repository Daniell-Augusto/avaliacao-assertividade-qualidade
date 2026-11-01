import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class AllOne {

    private static class Bucket {
        int count;
        Set<String> keys;
        Bucket prev;
        Bucket next;

        Bucket(int count) {
            this.count = count;
            this.keys = new HashSet<>();
        }
    }

    private final Map<String, Bucket> keyToBucket;
    private final Bucket head;
    private final Bucket tail;

    public AllOne() {
        keyToBucket = new HashMap<>();
        head = new Bucket(0);
        tail = new Bucket(0);
        head.next = tail;
        tail.prev = head;
    }

    public void inc(String key) {
        Bucket curBucket = keyToBucket.get(key);

        if (curBucket == null) {
            if (head.next.count == 1) {
                head.next.keys.add(key);
                keyToBucket.put(key, head.next);
            } else {
                Bucket newBucket = new Bucket(1);
                newBucket.keys.add(key);
                insertAfter(head, newBucket);
                keyToBucket.put(key, newBucket);
            }
        } else {
            int newCount = curBucket.count + 1;
            Bucket nextBucket = curBucket.next;
            if (nextBucket.count == newCount) {
                nextBucket.keys.add(key);
                keyToBucket.put(key, nextBucket);
            } else {
                Bucket newBucket = new Bucket(newCount);
                newBucket.keys.add(key);
                insertAfter(curBucket, newBucket);
                keyToBucket.put(key, newBucket);
            }

            curBucket.keys.remove(key);
            if (curBucket.keys.isEmpty()) {
                removeBucket(curBucket);
            }
        }
    }

    public void dec(String key) {
        Bucket curBucket = keyToBucket.get(key);

        if (curBucket.count == 1) {
            keyToBucket.remove(key);
        } else {
            int newCount = curBucket.count - 1;
            Bucket prevBucket = curBucket.prev;
            if (prevBucket.count == newCount) {
                prevBucket.keys.add(key);
                keyToBucket.put(key, prevBucket);
            } else {
                Bucket newBucket = new Bucket(newCount);
                newBucket.keys.add(key);
                insertAfter(prevBucket, newBucket);
                keyToBucket.put(key, newBucket);
            }
        }

        curBucket.keys.remove(key);
        if (curBucket.keys.isEmpty()) {
            removeBucket(curBucket);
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

    private void insertAfter(Bucket prevBucket, Bucket newBucket) {
        newBucket.next = prevBucket.next;
        newBucket.prev = prevBucket;
        prevBucket.next.prev = newBucket;
        prevBucket.next = newBucket;
    }

    private void removeBucket(Bucket bucket) {
        bucket.prev.next = bucket.next;
        bucket.next.prev = bucket.prev;
    }
}
