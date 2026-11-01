import java.util.*;

class RandomizedSet {

    private final Map<Integer, Integer> indexMap;
    private final List<Integer> values;

    public RandomizedSet() {
        indexMap = new HashMap<>();
        values = new ArrayList<>();
    }

    public boolean insert(int val) {
        if (indexMap.containsKey(val)) {
            return false;
        }
        indexMap.put(val, values.size());
        values.add(val);
        return true;
    }

    public boolean remove(int val) {
        Integer index = indexMap.get(val);
        if (index == null) {
            return false;
        }
        int lastIndex = values.size() - 1;
        int lastVal = values.get(lastIndex);
        values.set(index, lastVal);
        indexMap.put(lastVal, index);
        values.remove(lastIndex);
        indexMap.remove(val);
        return true;
    }

    public int getRandom() {
        return values.get(new Random().nextInt(values.size()));
    }
}
