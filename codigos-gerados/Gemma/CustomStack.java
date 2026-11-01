class CustomStack {

    private final int[] stack;
    private final int[] inc;
    private int top;
    private final int maxSize;

    public CustomStack(int maxSize) {
        this.maxSize = maxSize;
        this.stack = new int[maxSize];
        this.inc = new int[maxSize];
        this.top = -1;
    }

    public void push(int x) {
        if (top + 1 < maxSize) {
            top++;
            stack[top] = x;
        }
    }

    public int pop() {
        if (top < 0) {
            return -1;
        }

        int result = stack[top] + inc[top];
        if (top > 0) {
            inc[top - 1] += inc[top];
        }
        inc[top] = 0;
        top--;

        return result;
    }

    public void increment(int k, int val) {
        int index = Math.min(top, k - 1);
        if (index >= 0) {
            inc[index] += val;
        }
    }
}
