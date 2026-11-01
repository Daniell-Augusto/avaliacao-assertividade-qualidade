class ATM {

    private final long[] count = new long[5];
    private final long[] denominations = {20, 50, 100, 200, 500};

    public ATM() {
        
    }
    
    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < 5; i++) {
            count[i] += banknotesCount[i];
        }
    }
    
    public int[] withdraw(int amount) {
        long[] used = new long[5];
        long remaining = amount;

        for (int i = 4; i >= 0; i--) {
            used[i] = Math.min(remaining / denominations[i], count[i]);
            remaining -= used[i] * denominations[i];
        }

        if (remaining != 0) {
            return new int[]{-1};
        }

        int[] result = new int[5];
        for (int i = 0; i < 5; i++) {
            count[i] -= used[i];
            result[i] = (int) used[i];
        }
        return result;
    }
}
