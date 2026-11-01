import java.util.*;

class SummaryRanges {

    private final TreeMap<Integer, int[]> intervals;

    public SummaryRanges() {
        intervals = new TreeMap<>();
    }

    public void addNum(int value) {
        if (intervals.containsKey(value)) {
            return;
        }
        Map.Entry<Integer, int[]> lower = intervals.lowerEntry(value);
        Map.Entry<Integer, int[]> higher = intervals.higherEntry(value);

        if (lower != null && higher != null && lower.getValue()[1] + 1 == value && value + 1 == higher.getKey()) {
            lower.getValue()[1] = higher.getValue()[1];
            intervals.remove(higher.getKey());
        } else if (lower != null && lower.getValue()[1] + 1 >= value) {
            lower.getValue()[1] = Math.max(lower.getValue()[1], value);
        } else if (higher != null && value + 1 == higher.getKey()) {
            intervals.put(value, new int[]{value, higher.getValue()[1]});
            intervals.remove(higher.getKey());
        } else {
            intervals.put(value, new int[]{value, value});
        }
    }

    public int[][] getIntervals() {
        int[][] result = new int[intervals.size()][2];
        int i = 0;
        for (int[] interval : intervals.values()) {
            result[i++] = interval;
        }
        return result;
    }
}
