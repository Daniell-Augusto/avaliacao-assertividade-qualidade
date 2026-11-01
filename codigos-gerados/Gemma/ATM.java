class ATM {

    private final long[] counts;
    private final int[] values;

    public ATM() {
        counts = new long[5];
        values = new int[]{20, 50, 100, 200, 500};
    }

    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < 5; i++) {
            counts[i] += banknotesCount[i];
        }
    }

    public int[] withdraw(int amount) {
        int[] take = new int[5];
        long remaining = amount;

        for (int i = 4; i >= 0; i--) {
            long needed = remaining / values[i];
            long used = Math.min(needed, counts[i]);
            take[i] = (int) used;
            remaining -= used * values[i];
        }

        if (remaining != 0) {
            return new int[]{-1};
        }

        for (int i = 0; i < 5; i++) {
            counts[i] -= take[i];
        }

        return take;
    }
}
