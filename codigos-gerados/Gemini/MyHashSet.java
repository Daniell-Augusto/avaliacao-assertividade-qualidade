import java.util.LinkedList;

class MyHashSet {
    private final int BUCKET_SIZE = 769;
    private LinkedList<Integer>[] buckets;

    public MyHashSet() {
        buckets = new LinkedList[BUCKET_SIZE];
        for (int i = 0; i < BUCKET_SIZE; i++) {
            buckets[i] = new LinkedList<>();
        }
    }
    
    public void add(int key) {
        int index = key % BUCKET_SIZE;
        if (!buckets[index].contains(key)) {
            buckets[index].add(key);
        }
    }
    
    public void remove(int key) {
        int index = key % BUCKET_SIZE;
        buckets[index].remove(Integer.valueOf(key));
    }
    
    public boolean contains(int key) {
        int index = key % BUCKET_SIZE;
        return buckets[index].contains(key);
    }
}
