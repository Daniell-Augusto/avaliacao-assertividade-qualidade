class ATM {
    private long[] count;
    private int[] values = {20, 50, 100, 200, 500};

    public ATM() {
        count = new long[5];
    }
    
    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < 5; i++) {
            count[i] += banknotesCount[i];
        }
    }
    
    public int[] withdraw(long amount) {
        long[] tempCount = count.clone();
        int[] result = new int[5];
        
        for (int i = 4; i >= 0; i--) {
            if (amount <= 0) break;
            long needed = amount / values[i];
            long take = Math.min(needed, tempCount[i]);
            result[i] = (int) take;
            amount -= take * values[i];
            tempCount[i] -= take;
        }
        
        if (amount > 0) {
            return new int[]{-1};
        }
        
        count = tempCount;
        return result;
    }
}
