import java.util.Map;
import java.util.TreeMap;

class SummaryRanges {

    private final TreeMap<Integer, Integer> intervals;

    public SummaryRanges() {
        this.intervals = new TreeMap<>();
    }

    public void addNum(int value) {
        Map.Entry<Integer, Integer> lower = intervals.floorEntry(value);
        Map.Entry<Integer, Integer> higher = intervals.higherEntry(value);

        if (lower != null && lower.getValue() >= value) {
            return;
        }

        boolean mergeLeft = lower != null && lower.getValue() + 1 == value;
        boolean mergeRight = higher != null && higher.getKey() == value + 1;

        if (mergeLeft && mergeRight) {
            intervals.put(lower.getKey(), higher.getValue());
            intervals.remove(higher.getKey());
        } else if (mergeLeft) {
            intervals.put(lower.getKey(), value);
        } else if (mergeRight) {
            int end = higher.getValue();
            intervals.remove(higher.getKey());
            intervals.put(value, end);
        } else {
            intervals.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] result = new int[intervals.size()][2];
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : intervals.entrySet()) {
            result[i][0] = entry.getKey();
            result[i][1] = entry.getValue();
            i++;
        }
        return result;
    }
}
