import java.util.TreeMap;

class SummaryRanges {

    private final TreeMap<Integer, int[]> intervals;

    public SummaryRanges() {
        intervals = new TreeMap<>();
    }

    public void addNum(int value) {
        if (intervals.containsKey(value)) {
            return;
        }

        Integer lowKey = intervals.lowerKey(value);
        Integer highKey = intervals.higherKey(value);

        if (lowKey != null && intervals.get(lowKey)[1] >= value) {
            return;
        }

        boolean mergeLeft = lowKey != null && intervals.get(lowKey)[1] + 1 == value;
        boolean mergeRight = highKey != null && highKey == value + 1;

        if (mergeLeft && mergeRight) {
            intervals.get(lowKey)[1] = intervals.get(highKey)[1];
            intervals.remove(highKey);
        } else if (mergeLeft) {
            intervals.get(lowKey)[1] = value;
        } else if (mergeRight) {
            int rightEnd = intervals.get(highKey)[1];
            intervals.remove(highKey);
            intervals.put(value, new int[]{value, rightEnd});
        } else {
            intervals.put(value, new int[]{value, value});
        }
    }

    public int[][] getIntervals() {
        return intervals.values().toArray(new int[intervals.size()][]);
    }
}
