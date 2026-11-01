class MinStack {

    private int[] values = new int[30000];
    private int[] mins = new int[30000];
    private int size = 0;

    public MinStack() {
        
    }
    
    public void push(int value) {
        if (size == values.length) {
            int[] newValues = new int[values.length * 2];
            int[] newMins = new int[mins.length * 2];
            System.arraycopy(values, 0, newValues, 0, size);
            System.arraycopy(mins, 0, newMins, 0, size);
            values = newValues;
            mins = newMins;
        }
        values[size] = value;
        mins[size] = (size == 0) ? value : Math.min(mins[size - 1], value);
        size++;
    }
    
    public void pop() {
        size--;
    }
    
    public int top() {
        return values[size - 1];
    }
    
    public int getMin() {
        return mins[size - 1];
    }
}
