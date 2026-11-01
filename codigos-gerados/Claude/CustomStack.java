class CustomStack {

    private final int[] stack;
    private final int[] inc;
    private int top;

    public CustomStack(int maxSize) {
        this.stack = new int[maxSize];
        this.inc = new int[maxSize];
        this.top = -1;
    }

    public void push(int x) {
        if (top < stack.length - 1) {
            top++;
            stack[top] = x;
            inc[top] = 0;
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
        if (top < 0) {
            return;
        }
        int idx = Math.min(k, top + 1) - 1;
        inc[idx] += val;
    }
}
