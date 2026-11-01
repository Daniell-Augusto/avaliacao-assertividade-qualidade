import java.util.ArrayList;
import java.util.List;

class OrderedStream {

    private final String[] data;
    private int ptr;

    public OrderedStream(int n) {
        this.data = new String[n + 1];
        this.ptr = 1;
    }

    public List<String> insert(int idKey, String value) {
        data[idKey] = value;
        List<String> result = new ArrayList<>();
        while (ptr < data.length && data[ptr] != null) {
            result.add(data[ptr]);
            ptr++;
        }
        return result;
    }
}
