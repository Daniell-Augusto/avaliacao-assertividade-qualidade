class CustomStack {

    private int[] data;
    private int size;

    public CustomStack(int maxSize) {
        data = new int[maxSize];
        size = 0;
    }
    
    public void push(int x) {
        if (size < data.length) {
            data[size++] = x;
        }
    }
    
    public int pop() {
        if (size == 0) {
            return -1;
        }
        return data[--size];
    }
    
    public void increment(int k, int val) {
        int limit = Math.min(k, size);
        for (int i = 0; i < limit; i++) {
            data[i] += val;
        }
    }
}
