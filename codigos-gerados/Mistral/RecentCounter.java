class RecentCounter {

    private final ArrayDeque<Integer> queue = new ArrayDeque<>();

    public RecentCounter() {
        
    }
    
    public int ping(int t) {
        queue.offerLast(t);
        while (queue.peekFirst() < t - 3000) {
            queue.pollFirst();
        }
        return queue.size();
    }
}
