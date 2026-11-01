import java.util.TreeMap;

class SummaryRanges {
    private TreeMap<Integer, Integer> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }
    
    public void addNum(int value) {
        if (map.containsKey(value)) return;
        
        Integer low = map.lowerKey(value);
        Integer high = map.higherKey(value);
        
        if (low != null && high != null && map.get(low) + 1 == value && high == value + 1) {
            map.put(low, map.get(high));
            map.remove(high);
        } else if (low != null && map.get(low) + 1 >= value) {
            map.put(low, Math.max(map.get(low), value));
        } else if (high != null && high == value + 1) {
            map.put(value, map.get(high));
            map.remove(high);
        } else {
            map.put(value, value);
        }
    }
    
    public int[][] getIntervals() {
        int[][] result = new int[map.size()][2];
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            result[i][0] = entry.getKey();
            result[i][1] = entry.getValue();
            i++;
        }
        return result;
    }
}
